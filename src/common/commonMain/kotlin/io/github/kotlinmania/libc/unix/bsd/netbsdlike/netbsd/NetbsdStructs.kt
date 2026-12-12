@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.InAddrT
import io.github.kotlinmania.libc.unix.InPortT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.Sigval
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.UintptrT
import io.github.kotlinmania.libc.unix.bsd.BlkcntT
import io.github.kotlinmania.libc.unix.bsd.OffT
import io.github.kotlinmania.libc.unix.bsd.PATH_MAX
import io.github.kotlinmania.libc.unix.bsd.PthreadT
import io.github.kotlinmania.libc.unix.bsd.SaFamilyT
import io.github.kotlinmania.libc.unix.bsd.SocklenT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.IpcPerm
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.LwpidT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.InoT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.ModeT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.NlinkT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.SchedParam
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.TimeT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.DevT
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
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result

public open class Aiocb internal constructor(
    public var aioOffset: OffT,
    aioBufCtorArg: MutPtr,
    public var aioNbytes: SizeT,
    public var aioFildes: CInt,
    public var aioLioOpcode: CInt,
    public var aioReqprio: CInt,
    public var aioSigevent: Sigevent,
    public var state: CInt,
    public var errno: CInt,
    public var retval: SsizeT,
) {
    public var aioBuf: MutPtr = aioBufCtorArg
        internal set

    public open fun clone(): Aiocb = Aiocb(aioOffset, aioBuf, aioNbytes, aioFildes, aioLioOpcode, aioReqprio, aioSigevent, state, errno, retval)

    override fun toString(): String = "Aiocb(aioOffset=$aioOffset, aioBuf=$aioBuf, aioNbytes=$aioNbytes, aioFildes=$aioFildes, aioLioOpcode=$aioLioOpcode, aioReqprio=$aioReqprio, aioSigevent=$aioSigevent, state=$state, errno=$errno, retval=$retval)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Aiocb> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Aiocb",
                    fields =
                        listOf(
                            FieldSpec("aioOffset", 8L, 8L),
                            FieldSpec("aioBuf", 8L, 8L),
                            FieldSpec("aioNbytes", 8L, 8L),
                            FieldSpec("aioFildes", 4L, 4L),
                            FieldSpec("aioLioOpcode", 4L, 4L),
                            FieldSpec("aioReqprio", 4L, 4L),
                            FieldSpec("aioSigevent", Sigevent.typeLayout().sizeBytes, Sigevent.typeLayout().alignBytes),
                            FieldSpec("state", 4L, 4L),
                            FieldSpec("errno", 4L, 4L),
                            FieldSpec("retval", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Aiocb(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + 28L),
                        (PrimitiveLayouts.I32).readNative(addr + 32L),
                        (Sigevent.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioSigevent")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("state")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("errno")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("retval")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.aioOffset)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.aioBuf)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.aioNbytes)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.aioFildes)
                    (PrimitiveLayouts.I32).writeNative(addr + 28L, value.aioLioOpcode)
                    (PrimitiveLayouts.I32).writeNative(addr + 32L, value.aioReqprio)
                    (Sigevent.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioSigevent"), value.aioSigevent)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("state"), value.state)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("errno"), value.errno)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("retval"), value.retval)
                },
            )

        public fun typeLayout(): StructTypeLayout<Aiocb> = TYPE_LAYOUT

        public operator fun invoke(
            aioOffset: OffT,
            aioBuf: MutPtr,
            aioNbytes: SizeT,
            aioFildes: CInt,
            aioLioOpcode: CInt,
            aioReqprio: CInt,
            aioSigevent: Sigevent,
            state: CInt,
            errno: CInt,
            retval: SsizeT,
        ): Aiocb =
            Aiocb(
                aioOffset = aioOffset,
                aioBufCtorArg = aioBuf,
                aioNbytes = aioNbytes,
                aioFildes = aioFildes,
                aioLioOpcode = aioLioOpcode,
                aioReqprio = aioReqprio,
                aioSigevent = aioSigevent,
                state = state,
                errno = errno,
                retval = retval,
            )
    }
}

public open class GlobT internal constructor(
    public var glPathc: SizeT,
    public var glMatchc: SizeT,
    public var glOffs: SizeT,
    public var glFlags: CInt,
    glPathvCtorArg: MutPtr,
    unused3CtorArg: MutPtr,
    unused4CtorArg: MutPtr,
    unused5CtorArg: MutPtr,
    unused6CtorArg: MutPtr,
    unused7CtorArg: MutPtr,
    unused8CtorArg: MutPtr,
) {
    public var glPathv: MutPtr = glPathvCtorArg
        internal set

    public var unused3: MutPtr = unused3CtorArg
        internal set

    public var unused4: MutPtr = unused4CtorArg
        internal set

    public var unused5: MutPtr = unused5CtorArg
        internal set

    public var unused6: MutPtr = unused6CtorArg
        internal set

    public var unused7: MutPtr = unused7CtorArg
        internal set

    public var unused8: MutPtr = unused8CtorArg
        internal set

    public open fun clone(): GlobT = GlobT(glPathc, glMatchc, glOffs, glFlags, glPathv, unused3, unused4, unused5, unused6, unused7, unused8)

    override fun toString(): String = "GlobT(glPathc=$glPathc, glMatchc=$glMatchc, glOffs=$glOffs, glFlags=$glFlags, glPathv=$glPathv, unused3=$unused3, unused4=$unused4, unused5=$unused5, unused6=$unused6, unused7=$unused7, unused8=$unused8)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<GlobT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "GlobT",
                    fields =
                        listOf(
                            FieldSpec("glPathc", 8L, 8L),
                            FieldSpec("glMatchc", 8L, 8L),
                            FieldSpec("glOffs", 8L, 8L),
                            FieldSpec("glFlags", 4L, 4L),
                            FieldSpec("glPathv", 8L, 8L),
                            FieldSpec("unused3", 8L, 8L),
                            FieldSpec("unused4", 8L, 8L),
                            FieldSpec("unused5", 8L, 8L),
                            FieldSpec("unused6", 8L, 8L),
                            FieldSpec("unused7", 8L, 8L),
                            FieldSpec("unused8", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    GlobT(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 48L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 56L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 64L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 72L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 80L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.glPathc)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.glMatchc)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.glOffs)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.glFlags)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.glPathv)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.unused3)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 48L, value.unused4)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 56L, value.unused5)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 64L, value.unused6)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 72L, value.unused7)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 80L, value.unused8)
                },
            )

        public fun typeLayout(): StructTypeLayout<GlobT> = TYPE_LAYOUT

        public operator fun invoke(
            glPathc: SizeT,
            glMatchc: SizeT,
            glOffs: SizeT,
            glFlags: CInt,
            glPathv: MutPtr,
            unused3: MutPtr,
            unused4: MutPtr,
            unused5: MutPtr,
            unused6: MutPtr,
            unused7: MutPtr,
            unused8: MutPtr,
        ): GlobT =
            GlobT(
                glPathc = glPathc,
                glMatchc = glMatchc,
                glOffs = glOffs,
                glFlags = glFlags,
                glPathvCtorArg = glPathv,
                unused3CtorArg = unused3,
                unused4CtorArg = unused4,
                unused5CtorArg = unused5,
                unused6CtorArg = unused6,
                unused7CtorArg = unused7,
                unused8CtorArg = unused8,
            )
    }
}

public open class Tm internal constructor(
    public var tmSec: CInt,
    public var tmMin: CInt,
    public var tmHour: CInt,
    public var tmMday: CInt,
    public var tmMon: CInt,
    public var tmYear: CInt,
    public var tmWday: CInt,
    public var tmYday: CInt,
    public var tmIsdst: CInt,
    public var tmGmtoff: CLong,
    tmZoneCtorArg: MutPtr,
) {
    public var tmZone: MutPtr = tmZoneCtorArg
        internal set

    public open fun clone(): Tm = Tm(tmSec, tmMin, tmHour, tmMday, tmMon, tmYear, tmWday, tmYday, tmIsdst, tmGmtoff, tmZone)

    override fun toString(): String = "Tm(tmSec=$tmSec, tmMin=$tmMin, tmHour=$tmHour, tmMday=$tmMday, tmMon=$tmMon, tmYear=$tmYear, tmWday=$tmWday, tmYday=$tmYday, tmIsdst=$tmIsdst, tmGmtoff=$tmGmtoff, tmZone=$tmZone)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Tm> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Tm",
                    fields =
                        listOf(
                            FieldSpec("tmSec", 4L, 4L),
                            FieldSpec("tmMin", 4L, 4L),
                            FieldSpec("tmHour", 4L, 4L),
                            FieldSpec("tmMday", 4L, 4L),
                            FieldSpec("tmMon", 4L, 4L),
                            FieldSpec("tmYear", 4L, 4L),
                            FieldSpec("tmWday", 4L, 4L),
                            FieldSpec("tmYday", 4L, 4L),
                            FieldSpec("tmIsdst", 4L, 4L),
                            FieldSpec("tmGmtoff", 8L, 8L),
                            FieldSpec("tmZone", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Tm(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + 28L),
                        (PrimitiveLayouts.I32).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.tmSec)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.tmMin)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.tmHour)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.tmMday)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.tmMon)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.tmYear)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.tmWday)
                    (PrimitiveLayouts.I32).writeNative(addr + 28L, value.tmYday)
                    (PrimitiveLayouts.I32).writeNative(addr + 32L, value.tmIsdst)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.tmGmtoff)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 48L, value.tmZone)
                },
            )

        public fun typeLayout(): StructTypeLayout<Tm> = TYPE_LAYOUT

        public operator fun invoke(
            tmSec: CInt,
            tmMin: CInt,
            tmHour: CInt,
            tmMday: CInt,
            tmMon: CInt,
            tmYear: CInt,
            tmWday: CInt,
            tmYday: CInt,
            tmIsdst: CInt,
            tmGmtoff: CLong,
            tmZone: MutPtr,
        ): Tm =
            Tm(
                tmSec = tmSec,
                tmMin = tmMin,
                tmHour = tmHour,
                tmMday = tmMday,
                tmMon = tmMon,
                tmYear = tmYear,
                tmWday = tmWday,
                tmYday = tmYday,
                tmIsdst = tmIsdst,
                tmGmtoff = tmGmtoff,
                tmZoneCtorArg = tmZone,
            )
    }
}

public open class MqAttr(
    public var mqFlags: CLong,
    public var mqMaxmsg: CLong,
    public var mqMsgsize: CLong,
    public var mqCurmsgs: CLong,
) {
    public open fun clone(): MqAttr = MqAttr(mqFlags, mqMaxmsg, mqMsgsize, mqCurmsgs)

    override fun toString(): String = "MqAttr(mqFlags=$mqFlags, mqMaxmsg=$mqMaxmsg, mqMsgsize=$mqMsgsize, mqCurmsgs=$mqCurmsgs)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MqAttr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MqAttr",
                    fields =
                        listOf(
                            FieldSpec("mqFlags", 8L, 8L),
                            FieldSpec("mqMaxmsg", 8L, 8L),
                            FieldSpec("mqMsgsize", 8L, 8L),
                            FieldSpec("mqCurmsgs", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MqAttr(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.mqFlags)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.mqMaxmsg)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.mqMsgsize)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.mqCurmsgs)
                },
            )

        public fun typeLayout(): StructTypeLayout<MqAttr> = TYPE_LAYOUT
    }
}

public open class SigsetT(
    public var bits: UIntArray,
) {
    public open fun clone(): SigsetT = SigsetT(bits)

    override fun toString(): String = "SigsetT(bits=$bits)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SigsetT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SigsetT",
                    fields =
                        listOf(
                            FieldSpec("bits", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SigsetT(
                        (PrimitiveArrayLayouts.uIntArray(4)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(4)).writeNative(addr, value.bits)
                },
            )

        public fun typeLayout(): StructTypeLayout<SigsetT> = TYPE_LAYOUT
    }
}

public open class Stat(
    public var stDev: DevT,
    public var stMode: ModeT,
    public var stIno: InoT,
    public var stNlink: NlinkT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stRdev: DevT,
    public var stAtime: TimeT,
    public var stAtimensec: CLong,
    public var stMtime: TimeT,
    public var stMtimensec: CLong,
    public var stCtime: TimeT,
    public var stCtimensec: CLong,
    public var stBirthtime: TimeT,
    public var stBirthtimensec: CLong,
    public var stSize: OffT,
    public var stBlocks: BlkcntT,
    public var stBlksize: BlksizeT,
    public var stFlags: UInt,
    public var stGen: UInt,
    public var stSpare: UIntArray,
) {
    public open fun clone(): Stat = Stat(stDev, stMode, stIno, stNlink, stUid, stGid, stRdev, stAtime, stAtimensec, stMtime, stMtimensec, stCtime, stCtimensec, stBirthtime, stBirthtimensec, stSize, stBlocks, stBlksize, stFlags, stGen, stSpare)

    override fun toString(): String = "Stat(stDev=$stDev, stMode=$stMode, stIno=$stIno, stNlink=$stNlink, stUid=$stUid, stGid=$stGid, stRdev=$stRdev, stAtime=$stAtime, stAtimensec=$stAtimensec, stMtime=$stMtime, stMtimensec=$stMtimensec, stCtime=$stCtime, stCtimensec=$stCtimensec, stBirthtime=$stBirthtime, stBirthtimensec=$stBirthtimensec, stSize=$stSize, stBlocks=$stBlocks, stBlksize=$stBlksize, stFlags=$stFlags, stGen=$stGen, stSpare=$stSpare)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stDev", 4L, 4L),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stIno", 8L, 8L),
                            FieldSpec("stNlink", 4L, 4L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", 4L, 4L),
                            FieldSpec("stAtime", 8L, 8L),
                            FieldSpec("stAtimensec", 8L, 8L),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimensec", 8L, 8L),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimensec", 8L, 8L),
                            FieldSpec("stBirthtime", 8L, 8L),
                            FieldSpec("stBirthtimensec", 8L, 8L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stBlksize", 4L, 4L),
                            FieldSpec("stFlags", 4L, 4L),
                            FieldSpec("stGen", 4L, 4L),
                            FieldSpec("stSpare", 8L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + 28L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.I64).readNative(addr + 88L),
                        (PrimitiveLayouts.I64).readNative(addr + 96L),
                        (PrimitiveLayouts.I64).readNative(addr + 104L),
                        (PrimitiveLayouts.I32).readNative(addr + 112L),
                        (PrimitiveLayouts.U32).readNative(addr + 116L),
                        (PrimitiveLayouts.U32).readNative(addr + 120L),
                        (PrimitiveArrayLayouts.uIntArray(2)).readNative(addr + 124L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.stMode)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.stIno)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.stGid)
                    (PrimitiveLayouts.I32).writeNative(addr + 28L, value.stRdev)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.stAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.stAtimensec)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.stMtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.stMtimensec)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.stCtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.stCtimensec)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.stBirthtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 88L, value.stBirthtimensec)
                    (PrimitiveLayouts.I64).writeNative(addr + 96L, value.stSize)
                    (PrimitiveLayouts.I64).writeNative(addr + 104L, value.stBlocks)
                    (PrimitiveLayouts.I32).writeNative(addr + 112L, value.stBlksize)
                    (PrimitiveLayouts.U32).writeNative(addr + 116L, value.stFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 120L, value.stGen)
                    (PrimitiveArrayLayouts.uIntArray(2)).writeNative(addr + 124L, value.stSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
    }
}

public open class Addrinfo internal constructor(
    public var aiFlags: CInt,
    public var aiFamily: CInt,
    public var aiSocktype: CInt,
    public var aiProtocol: CInt,
    public var aiAddrlen: SocklenT,
    aiCanonnameCtorArg: MutPtr,
    aiAddrCtorArg: MutPtr,
    aiNextCtorArg: MutPtr,
) {
    public var aiCanonname: MutPtr = aiCanonnameCtorArg
        internal set

    public var aiAddr: MutPtr = aiAddrCtorArg
        internal set

    public var aiNext: MutPtr = aiNextCtorArg
        internal set

    public open fun clone(): Addrinfo = Addrinfo(aiFlags, aiFamily, aiSocktype, aiProtocol, aiAddrlen, aiCanonname, aiAddr, aiNext)

    override fun toString(): String = "Addrinfo(aiFlags=$aiFlags, aiFamily=$aiFamily, aiSocktype=$aiSocktype, aiProtocol=$aiProtocol, aiAddrlen=$aiAddrlen, aiCanonname=$aiCanonname, aiAddr=$aiAddr, aiNext=$aiNext)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Addrinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Addrinfo",
                    fields =
                        listOf(
                            FieldSpec("aiFlags", 4L, 4L),
                            FieldSpec("aiFamily", 4L, 4L),
                            FieldSpec("aiSocktype", 4L, 4L),
                            FieldSpec("aiProtocol", 4L, 4L),
                            FieldSpec("aiAddrlen", 4L, 4L),
                            FieldSpec("aiCanonname", 8L, 8L),
                            FieldSpec("aiAddr", 8L, 8L),
                            FieldSpec("aiNext", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Addrinfo(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.aiFlags)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.aiFamily)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.aiSocktype)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.aiProtocol)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.aiAddrlen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.aiCanonname)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.aiAddr)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.aiNext)
                },
            )

        public fun typeLayout(): StructTypeLayout<Addrinfo> = TYPE_LAYOUT

        public operator fun invoke(
            aiFlags: CInt,
            aiFamily: CInt,
            aiSocktype: CInt,
            aiProtocol: CInt,
            aiAddrlen: SocklenT,
            aiCanonname: MutPtr,
            aiAddr: MutPtr,
            aiNext: MutPtr,
        ): Addrinfo =
            Addrinfo(
                aiFlags = aiFlags,
                aiFamily = aiFamily,
                aiSocktype = aiSocktype,
                aiProtocol = aiProtocol,
                aiAddrlen = aiAddrlen,
                aiCanonnameCtorArg = aiCanonname,
                aiAddrCtorArg = aiAddr,
                aiNextCtorArg = aiNext,
            )
    }
}

public open class SiginfoT(
    public var siSigno: CInt,
    internal var siCode: CInt,
    internal var siErrno: CInt,
    public var pad1: CInt,
    internal var siAddr: MutPtr,
    public var pad2: ULongArray,
) {
    public open fun clone(): SiginfoT = SiginfoT(siSigno, siCode, siErrno, pad1, siAddr, pad2)

    override fun toString(): String = "SiginfoT(siSigno=$siSigno, siCode=$siCode, siErrno=$siErrno, pad1=$pad1, siAddr=$siAddr, pad2=$pad2)"

    public open fun siAddr(): MutPtr = this.siAddr

    public open fun siCode(): CInt = this.siCode

    public open fun siErrno(): CInt = this.siErrno

    public open fun siPid(): PidT {
        open class SiginfoTimer(
            public var siSigno: CInt,
            public var siErrno: CInt,
            public var siCode: CInt,
            public var pad1: CInt,
            public var pid: PidT,
        )
        fun localTypeLayoutL79C15(): StructTypeLayout<SiginfoTimer> {
            val structLayout =
                StructLayout.compute(
                    name = "SiginfoTimer",
                    fields =
                        listOf(
                            FieldSpec("siSigno", 4L, 4L),
                            FieldSpec("siErrno", 4L, 4L),
                            FieldSpec("siCode", 4L, 4L),
                            FieldSpec("pad1", 4L, 4L),
                            FieldSpec("pid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                )
            return StructTypeLayout(
                structLayout,
                { addr ->
                    SiginfoTimer(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.siErrno)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.siCode)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.pad1)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.pid)
                },
            )
        }
        return (localTypeLayoutL79C15()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress).pid
    }

    public open fun siUid(): UidT {
        open class SiginfoTimer(
            public var siSigno: CInt,
            public var siErrno: CInt,
            public var siCode: CInt,
            public var pad1: CInt,
            public var pid: PidT,
            public var uid: UidT,
        )
        fun localTypeLayoutL92C15(): StructTypeLayout<SiginfoTimer> {
            val structLayout =
                StructLayout.compute(
                    name = "SiginfoTimer",
                    fields =
                        listOf(
                            FieldSpec("siSigno", 4L, 4L),
                            FieldSpec("siErrno", 4L, 4L),
                            FieldSpec("siCode", 4L, 4L),
                            FieldSpec("pad1", 4L, 4L),
                            FieldSpec("pid", 4L, 4L),
                            FieldSpec("uid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                )
            return StructTypeLayout(
                structLayout,
                { addr ->
                    SiginfoTimer(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.siErrno)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.siCode)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.pad1)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.pid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.uid)
                },
            )
        }
        return (localTypeLayoutL92C15()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress).uid
    }

    public open fun siValue(): Sigval {
        open class SiginfoTimer(
            public var siSigno: CInt,
            public var siErrno: CInt,
            public var siCode: CInt,
            public var pad1: CInt,
            public var pid: PidT,
            public var uid: UidT,
            public var value: Sigval,
        )
        fun localTypeLayoutL106C15(): StructTypeLayout<SiginfoTimer> {
            val structLayout =
                StructLayout.compute(
                    name = "SiginfoTimer",
                    fields =
                        listOf(
                            FieldSpec("siSigno", 4L, 4L),
                            FieldSpec("siErrno", 4L, 4L),
                            FieldSpec("siCode", 4L, 4L),
                            FieldSpec("pad1", 4L, 4L),
                            FieldSpec("pid", 4L, 4L),
                            FieldSpec("uid", 4L, 4L),
                            FieldSpec("value", Sigval.typeLayout().sizeBytes, Sigval.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                )
            return StructTypeLayout(
                structLayout,
                { addr ->
                    SiginfoTimer(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (Sigval.typeLayout()).readNative(addr + structLayout.offsetOf("value")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.siErrno)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.siCode)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.pad1)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.pid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.uid)
                    (Sigval.typeLayout()).writeNative(addr + structLayout.offsetOf("value"), value.value)
                },
            )
        }
        return (localTypeLayoutL106C15()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress).value
    }

    public open fun siStatus(): CInt {
        open class SiginfoTimer(
            public var siSigno: CInt,
            public var siErrno: CInt,
            public var siCode: CInt,
            public var pad1: CInt,
            public var pid: PidT,
            public var uid: UidT,
            public var status: CInt,
        )
        fun localTypeLayoutL121C15(): StructTypeLayout<SiginfoTimer> {
            val structLayout =
                StructLayout.compute(
                    name = "SiginfoTimer",
                    fields =
                        listOf(
                            FieldSpec("siSigno", 4L, 4L),
                            FieldSpec("siErrno", 4L, 4L),
                            FieldSpec("siCode", 4L, 4L),
                            FieldSpec("pad1", 4L, 4L),
                            FieldSpec("pid", 4L, 4L),
                            FieldSpec("uid", 4L, 4L),
                            FieldSpec("status", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                )
            return StructTypeLayout(
                structLayout,
                { addr ->
                    SiginfoTimer(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.siErrno)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.siCode)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.pad1)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.pid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.uid)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.status)
                },
            )
        }
        return (localTypeLayoutL121C15()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress).status
    }

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SiginfoT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SiginfoT",
                    fields =
                        listOf(
                            FieldSpec("siSigno", 4L, 4L),
                            FieldSpec("siCode", 4L, 4L),
                            FieldSpec("siErrno", 4L, 4L),
                            FieldSpec("pad1", 4L, 4L),
                            FieldSpec("siAddr", 8L, 8L),
                            FieldSpec("pad2", 104L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SiginfoT(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveArrayLayouts.uLongArray(13)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.siCode)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.siErrno)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.pad1)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.siAddr)
                    (PrimitiveArrayLayouts.uLongArray(13)).writeNative(addr + 24L, value.pad2)
                },
            )

        public fun typeLayout(): StructTypeLayout<SiginfoT> = TYPE_LAYOUT
    }
}

public open class PthreadAttrT internal constructor(
    public var ptaMagic: CUint,
    public var ptaFlags: CInt,
    ptaPrivateCtorArg: MutPtr,
) {
    public var ptaPrivate: MutPtr = ptaPrivateCtorArg
        internal set

    public open fun clone(): PthreadAttrT = PthreadAttrT(ptaMagic, ptaFlags, ptaPrivate)

    override fun toString(): String = "PthreadAttrT(ptaMagic=$ptaMagic, ptaFlags=$ptaFlags, ptaPrivate=$ptaPrivate)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadAttrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadAttrT",
                    fields =
                        listOf(
                            FieldSpec("ptaMagic", 4L, 4L),
                            FieldSpec("ptaFlags", 4L, 4L),
                            FieldSpec("ptaPrivate", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadAttrT(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.ptaMagic)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.ptaFlags)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.ptaPrivate)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadAttrT> = TYPE_LAYOUT

        public operator fun invoke(
            ptaMagic: CUint,
            ptaFlags: CInt,
            ptaPrivate: MutPtr,
        ): PthreadAttrT =
            PthreadAttrT(
                ptaMagic = ptaMagic,
                ptaFlags = ptaFlags,
                ptaPrivateCtorArg = ptaPrivate,
            )
    }
}

public open class PthreadMutexT internal constructor(
    public var ptmMagic: CUint,
    public var ptmErrorcheck: PthreadSpinT,
    public var ptmPad1: UByteArray,
    // actually a union with a non-unused, 0-initialized field
    public var ptmUnused: PthreadSpinT,
    public var ptmPad2: UByteArray,
    ptmOwnerCtorArg: PthreadT,
    ptmWaitersCtorArg: MutPtr,
    public var ptmRecursed: CUint,
    ptmSpare2CtorArg: MutPtr,
) {
    public var ptmOwner: PthreadT = ptmOwnerCtorArg
        internal set

    public var ptmWaiters: MutPtr = ptmWaitersCtorArg
        internal set

    public var ptmSpare2: MutPtr = ptmSpare2CtorArg
        internal set

    public open fun clone(): PthreadMutexT = PthreadMutexT(ptmMagic, ptmErrorcheck, ptmPad1, ptmUnused, ptmPad2, ptmOwner, ptmWaiters, ptmRecursed, ptmSpare2)

    override fun toString(): String = "PthreadMutexT(ptmMagic=$ptmMagic, ptmErrorcheck=$ptmErrorcheck, ptmPad1=$ptmPad1, ptmUnused=$ptmUnused, ptmPad2=$ptmPad2, ptmOwner=$ptmOwner, ptmWaiters=$ptmWaiters, ptmRecursed=$ptmRecursed, ptmSpare2=$ptmSpare2)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexT",
                    fields =
                        listOf(
                            FieldSpec("ptmMagic", 4L, 4L),
                            FieldSpec("ptmErrorcheck", 1L, 1L),
                            FieldSpec("ptmPad1", 3L, 1L),
                            FieldSpec("ptmUnused", 1L, 1L),
                            FieldSpec("ptmPad2", 3L, 1L),
                            FieldSpec("ptmOwner", 8L, 8L),
                            FieldSpec("ptmWaiters", 8L, 8L),
                            FieldSpec("ptmRecursed", 4L, 4L),
                            FieldSpec("ptmSpare2", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexT(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uByteArray(3)).readNative(addr + 5L),
                        (PrimitiveLayouts.U8).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uByteArray(3)).readNative(addr + 9L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.ptmMagic)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.ptmErrorcheck)
                    (PrimitiveArrayLayouts.uByteArray(3)).writeNative(addr + 5L, value.ptmPad1)
                    (PrimitiveLayouts.U8).writeNative(addr + 8L, value.ptmUnused)
                    (PrimitiveArrayLayouts.uByteArray(3)).writeNative(addr + 9L, value.ptmPad2)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.ptmOwner)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.ptmWaiters)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.ptmRecursed)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.ptmSpare2)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexT> = TYPE_LAYOUT

        public operator fun invoke(
            ptmMagic: CUint,
            ptmErrorcheck: PthreadSpinT,
            ptmPad1: UByteArray,
            ptmUnused: PthreadSpinT,
            ptmPad2: UByteArray,
            ptmOwner: PthreadT,
            ptmWaiters: MutPtr,
            ptmRecursed: CUint,
            ptmSpare2: MutPtr,
        ): PthreadMutexT =
            PthreadMutexT(
                ptmMagic = ptmMagic,
                ptmErrorcheck = ptmErrorcheck,
                ptmPad1 = ptmPad1,
                ptmUnused = ptmUnused,
                ptmPad2 = ptmPad2,
                ptmOwnerCtorArg = ptmOwner,
                ptmWaitersCtorArg = ptmWaiters,
                ptmRecursed = ptmRecursed,
                ptmSpare2CtorArg = ptmSpare2,
            )
    }
}

public open class PthreadMutexattrT internal constructor(
    public var ptmaMagic: CUint,
    ptmaPrivateCtorArg: MutPtr,
) {
    public var ptmaPrivate: MutPtr = ptmaPrivateCtorArg
        internal set

    public open fun clone(): PthreadMutexattrT = PthreadMutexattrT(ptmaMagic, ptmaPrivate)

    override fun toString(): String = "PthreadMutexattrT(ptmaMagic=$ptmaMagic, ptmaPrivate=$ptmaPrivate)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexattrT",
                    fields =
                        listOf(
                            FieldSpec("ptmaMagic", 4L, 4L),
                            FieldSpec("ptmaPrivate", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexattrT(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.ptmaMagic)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.ptmaPrivate)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexattrT> = TYPE_LAYOUT

        public operator fun invoke(
            ptmaMagic: CUint,
            ptmaPrivate: MutPtr,
        ): PthreadMutexattrT =
            PthreadMutexattrT(
                ptmaMagic = ptmaMagic,
                ptmaPrivateCtorArg = ptmaPrivate,
            )
    }
}

public open class PthreadRwlockattrT internal constructor(
    public var ptraMagic: CUint,
    ptraPrivateCtorArg: MutPtr,
) {
    public var ptraPrivate: MutPtr = ptraPrivateCtorArg
        internal set

    public open fun clone(): PthreadRwlockattrT = PthreadRwlockattrT(ptraMagic, ptraPrivate)

    override fun toString(): String = "PthreadRwlockattrT(ptraMagic=$ptraMagic, ptraPrivate=$ptraPrivate)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockattrT",
                    fields =
                        listOf(
                            FieldSpec("ptraMagic", 4L, 4L),
                            FieldSpec("ptraPrivate", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockattrT(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.ptraMagic)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.ptraPrivate)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockattrT> = TYPE_LAYOUT

        public operator fun invoke(
            ptraMagic: CUint,
            ptraPrivate: MutPtr,
        ): PthreadRwlockattrT =
            PthreadRwlockattrT(
                ptraMagic = ptraMagic,
                ptraPrivateCtorArg = ptraPrivate,
            )
    }
}

public open class PthreadCondT internal constructor(
    public var ptcMagic: CUint,
    public var ptcLock: PthreadSpinT,
    ptcWaitersFirstCtorArg: MutPtr,
    ptcWaitersLastCtorArg: MutPtr,
    ptcMutexCtorArg: MutPtr,
    ptcPrivateCtorArg: MutPtr,
) {
    public var ptcWaitersFirst: MutPtr = ptcWaitersFirstCtorArg
        internal set

    public var ptcWaitersLast: MutPtr = ptcWaitersLastCtorArg
        internal set

    public var ptcMutex: MutPtr = ptcMutexCtorArg
        internal set

    public var ptcPrivate: MutPtr = ptcPrivateCtorArg
        internal set

    public open fun clone(): PthreadCondT = PthreadCondT(ptcMagic, ptcLock, ptcWaitersFirst, ptcWaitersLast, ptcMutex, ptcPrivate)

    override fun toString(): String = "PthreadCondT(ptcMagic=$ptcMagic, ptcLock=$ptcLock, ptcWaitersFirst=$ptcWaitersFirst, ptcWaitersLast=$ptcWaitersLast, ptcMutex=$ptcMutex, ptcPrivate=$ptcPrivate)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadCondT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadCondT",
                    fields =
                        listOf(
                            FieldSpec("ptcMagic", 4L, 4L),
                            FieldSpec("ptcLock", 1L, 1L),
                            FieldSpec("ptcWaitersFirst", 8L, 8L),
                            FieldSpec("ptcWaitersLast", 8L, 8L),
                            FieldSpec("ptcMutex", 8L, 8L),
                            FieldSpec("ptcPrivate", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondT(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 4L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.ptcMagic)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.ptcLock)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.ptcWaitersFirst)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.ptcWaitersLast)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.ptcMutex)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.ptcPrivate)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadCondT> = TYPE_LAYOUT

        public operator fun invoke(
            ptcMagic: CUint,
            ptcLock: PthreadSpinT,
            ptcWaitersFirst: MutPtr,
            ptcWaitersLast: MutPtr,
            ptcMutex: MutPtr,
            ptcPrivate: MutPtr,
        ): PthreadCondT =
            PthreadCondT(
                ptcMagic = ptcMagic,
                ptcLock = ptcLock,
                ptcWaitersFirstCtorArg = ptcWaitersFirst,
                ptcWaitersLastCtorArg = ptcWaitersLast,
                ptcMutexCtorArg = ptcMutex,
                ptcPrivateCtorArg = ptcPrivate,
            )
    }
}

public open class PthreadCondattrT internal constructor(
    public var ptcaMagic: CUint,
    ptcaPrivateCtorArg: MutPtr,
) {
    public var ptcaPrivate: MutPtr = ptcaPrivateCtorArg
        internal set

    public open fun clone(): PthreadCondattrT = PthreadCondattrT(ptcaMagic, ptcaPrivate)

    override fun toString(): String = "PthreadCondattrT(ptcaMagic=$ptcaMagic, ptcaPrivate=$ptcaPrivate)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadCondattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadCondattrT",
                    fields =
                        listOf(
                            FieldSpec("ptcaMagic", 4L, 4L),
                            FieldSpec("ptcaPrivate", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondattrT(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.ptcaMagic)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.ptcaPrivate)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadCondattrT> = TYPE_LAYOUT

        public operator fun invoke(
            ptcaMagic: CUint,
            ptcaPrivate: MutPtr,
        ): PthreadCondattrT =
            PthreadCondattrT(
                ptcaMagic = ptcaMagic,
                ptcaPrivateCtorArg = ptcaPrivate,
            )
    }
}

public open class PthreadRwlockT internal constructor(
    public var ptrMagic: CUint,
    public var ptrInterlock: PthreadSpinT,
    ptrRblockedFirstCtorArg: MutPtr,
    ptrRblockedLastCtorArg: MutPtr,
    ptrWblockedFirstCtorArg: MutPtr,
    ptrWblockedLastCtorArg: MutPtr,
    public var ptrNreaders: CUint,
    ptrOwnerCtorArg: PthreadT,
    ptrPrivateCtorArg: MutPtr,
) {
    public var ptrRblockedFirst: MutPtr = ptrRblockedFirstCtorArg
        internal set

    public var ptrRblockedLast: MutPtr = ptrRblockedLastCtorArg
        internal set

    public var ptrWblockedFirst: MutPtr = ptrWblockedFirstCtorArg
        internal set

    public var ptrWblockedLast: MutPtr = ptrWblockedLastCtorArg
        internal set

    public var ptrOwner: PthreadT = ptrOwnerCtorArg
        internal set

    public var ptrPrivate: MutPtr = ptrPrivateCtorArg
        internal set

    public open fun clone(): PthreadRwlockT = PthreadRwlockT(ptrMagic, ptrInterlock, ptrRblockedFirst, ptrRblockedLast, ptrWblockedFirst, ptrWblockedLast, ptrNreaders, ptrOwner, ptrPrivate)

    override fun toString(): String = "PthreadRwlockT(ptrMagic=$ptrMagic, ptrInterlock=$ptrInterlock, ptrRblockedFirst=$ptrRblockedFirst, ptrRblockedLast=$ptrRblockedLast, ptrWblockedFirst=$ptrWblockedFirst, ptrWblockedLast=$ptrWblockedLast, ptrNreaders=$ptrNreaders, ptrOwner=$ptrOwner, ptrPrivate=$ptrPrivate)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockT",
                    fields =
                        listOf(
                            FieldSpec("ptrMagic", 4L, 4L),
                            FieldSpec("ptrInterlock", 1L, 1L),
                            FieldSpec("ptrRblockedFirst", 8L, 8L),
                            FieldSpec("ptrRblockedLast", 8L, 8L),
                            FieldSpec("ptrWblockedFirst", 8L, 8L),
                            FieldSpec("ptrWblockedLast", 8L, 8L),
                            FieldSpec("ptrNreaders", 4L, 4L),
                            FieldSpec("ptrOwner", 8L, 8L),
                            FieldSpec("ptrPrivate", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockT(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 4L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 56L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.ptrMagic)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.ptrInterlock)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.ptrRblockedFirst)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.ptrRblockedLast)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.ptrWblockedFirst)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.ptrWblockedLast)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.ptrNreaders)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.ptrOwner)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 56L, value.ptrPrivate)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockT> = TYPE_LAYOUT

        public operator fun invoke(
            ptrMagic: CUint,
            ptrInterlock: PthreadSpinT,
            ptrRblockedFirst: MutPtr,
            ptrRblockedLast: MutPtr,
            ptrWblockedFirst: MutPtr,
            ptrWblockedLast: MutPtr,
            ptrNreaders: CUint,
            ptrOwner: PthreadT,
            ptrPrivate: MutPtr,
        ): PthreadRwlockT =
            PthreadRwlockT(
                ptrMagic = ptrMagic,
                ptrInterlock = ptrInterlock,
                ptrRblockedFirstCtorArg = ptrRblockedFirst,
                ptrRblockedLastCtorArg = ptrRblockedLast,
                ptrWblockedFirstCtorArg = ptrWblockedFirst,
                ptrWblockedLastCtorArg = ptrWblockedLast,
                ptrNreaders = ptrNreaders,
                ptrOwnerCtorArg = ptrOwner,
                ptrPrivateCtorArg = ptrPrivate,
            )
    }
}

public open class PthreadSpinlockT(
    public var ptsMagic: CUint,
    public var ptsSpin: PthreadSpinT,
    public var ptsFlags: CInt,
) {
    public open fun clone(): PthreadSpinlockT = PthreadSpinlockT(ptsMagic, ptsSpin, ptsFlags)

    override fun toString(): String = "PthreadSpinlockT(ptsMagic=$ptsMagic, ptsSpin=$ptsSpin, ptsFlags=$ptsFlags)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadSpinlockT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadSpinlockT",
                    fields =
                        listOf(
                            FieldSpec("ptsMagic", 4L, 4L),
                            FieldSpec("ptsSpin", 1L, 1L),
                            FieldSpec("ptsFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadSpinlockT(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.ptsMagic)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.ptsSpin)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.ptsFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadSpinlockT> = TYPE_LAYOUT
    }
}

public open class Kevent internal constructor(
    public var ident: UintptrT,
    public var filter: UInt,
    public var flags: UInt,
    public var fflags: UInt,
    public var data: Long,
    udataCtorArg: MutPtr,
) {
    public var udata: MutPtr = udataCtorArg
        internal set

    public open fun clone(): Kevent = Kevent(ident, filter, flags, fflags, data, udata)

    override fun toString(): String = "Kevent(ident=$ident, filter=$filter, flags=$flags, fflags=$fflags, data=$data, udata=$udata)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Kevent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Kevent",
                    fields =
                        listOf(
                            FieldSpec("ident", 8L, 8L),
                            FieldSpec("filter", 4L, 4L),
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("fflags", 4L, 4L),
                            FieldSpec("data", 8L, 8L),
                            FieldSpec("udata", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Kevent(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.ident)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.filter)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.flags)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.fflags)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.data)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.udata)
                },
            )

        public fun typeLayout(): StructTypeLayout<Kevent> = TYPE_LAYOUT

        public operator fun invoke(
            ident: UintptrT,
            filter: UInt,
            flags: UInt,
            fflags: UInt,
            data: Long,
            udata: MutPtr,
        ): Kevent =
            Kevent(
                ident = ident,
                filter = filter,
                flags = flags,
                fflags = fflags,
                data = data,
                udataCtorArg = udata,
            )
    }
}

public open class Dqblk(
    public var dqbBhardlimit: UInt,
    public var dqbBsoftlimit: UInt,
    public var dqbCurblocks: UInt,
    public var dqbIhardlimit: UInt,
    public var dqbIsoftlimit: UInt,
    public var dqbCurinodes: UInt,
    public var dqbBtime: Int,
    public var dqbItime: Int,
) {
    public open fun clone(): Dqblk = Dqblk(dqbBhardlimit, dqbBsoftlimit, dqbCurblocks, dqbIhardlimit, dqbIsoftlimit, dqbCurinodes, dqbBtime, dqbItime)

    override fun toString(): String = "Dqblk(dqbBhardlimit=$dqbBhardlimit, dqbBsoftlimit=$dqbBsoftlimit, dqbCurblocks=$dqbCurblocks, dqbIhardlimit=$dqbIhardlimit, dqbIsoftlimit=$dqbIsoftlimit, dqbCurinodes=$dqbCurinodes, dqbBtime=$dqbBtime, dqbItime=$dqbItime)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dqblk> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dqblk",
                    fields =
                        listOf(
                            FieldSpec("dqbBhardlimit", 4L, 4L),
                            FieldSpec("dqbBsoftlimit", 4L, 4L),
                            FieldSpec("dqbCurblocks", 4L, 4L),
                            FieldSpec("dqbIhardlimit", 4L, 4L),
                            FieldSpec("dqbIsoftlimit", 4L, 4L),
                            FieldSpec("dqbCurinodes", 4L, 4L),
                            FieldSpec("dqbBtime", 4L, 4L),
                            FieldSpec("dqbItime", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dqblk(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.dqbBhardlimit)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.dqbBsoftlimit)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.dqbCurblocks)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.dqbIhardlimit)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.dqbIsoftlimit)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.dqbCurinodes)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.dqbBtime)
                    (PrimitiveLayouts.I32).writeNative(addr + 28L, value.dqbItime)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dqblk> = TYPE_LAYOUT
    }
}

public open class DlInfo internal constructor(
    dliFnameCtorArg: ConstPtr,
    dliFbaseCtorArg: MutPtr,
    dliSnameCtorArg: ConstPtr,
    dliSaddrCtorArg: ConstPtr,
) {
    public var dliFname: ConstPtr = dliFnameCtorArg
        internal set

    public var dliFbase: MutPtr = dliFbaseCtorArg
        internal set

    public var dliSname: ConstPtr = dliSnameCtorArg
        internal set

    public var dliSaddr: ConstPtr = dliSaddrCtorArg
        internal set

    public open fun clone(): DlInfo = DlInfo(dliFname, dliFbase, dliSname, dliSaddr)

    override fun toString(): String = "DlInfo(dliFname=$dliFname, dliFbase=$dliFbase, dliSname=$dliSname, dliSaddr=$dliSaddr)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DlInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DlInfo",
                    fields =
                        listOf(
                            FieldSpec("dliFname", 8L, 8L),
                            FieldSpec("dliFbase", 8L, 8L),
                            FieldSpec("dliSname", 8L, 8L),
                            FieldSpec("dliSaddr", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DlInfo(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.dliFname)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.dliFbase)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 16L, value.dliSname)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 24L, value.dliSaddr)
                },
            )

        public fun typeLayout(): StructTypeLayout<DlInfo> = TYPE_LAYOUT

        public operator fun invoke(
            dliFname: ConstPtr,
            dliFbase: MutPtr,
            dliSname: ConstPtr,
            dliSaddr: ConstPtr,
        ): DlInfo =
            DlInfo(
                dliFnameCtorArg = dliFname,
                dliFbaseCtorArg = dliFbase,
                dliSnameCtorArg = dliSname,
                dliSaddrCtorArg = dliSaddr,
            )
    }
}

public open class Lconv internal constructor(
    decimalPointCtorArg: MutPtr,
    thousandsSepCtorArg: MutPtr,
    groupingCtorArg: MutPtr,
    intCurrSymbolCtorArg: MutPtr,
    currencySymbolCtorArg: MutPtr,
    monDecimalPointCtorArg: MutPtr,
    monThousandsSepCtorArg: MutPtr,
    monGroupingCtorArg: MutPtr,
    positiveSignCtorArg: MutPtr,
    negativeSignCtorArg: MutPtr,
    public var intFracDigits: CChar,
    public var fracDigits: CChar,
    public var pCsPrecedes: CChar,
    public var pSepBySpace: CChar,
    public var nCsPrecedes: CChar,
    public var nSepBySpace: CChar,
    public var pSignPosn: CChar,
    public var nSignPosn: CChar,
    public var intPCsPrecedes: CChar,
    public var intNCsPrecedes: CChar,
    public var intPSepBySpace: CChar,
    public var intNSepBySpace: CChar,
    public var intPSignPosn: CChar,
    public var intNSignPosn: CChar,
) {
    public var decimalPoint: MutPtr = decimalPointCtorArg
        internal set

    public var thousandsSep: MutPtr = thousandsSepCtorArg
        internal set

    public var grouping: MutPtr = groupingCtorArg
        internal set

    public var intCurrSymbol: MutPtr = intCurrSymbolCtorArg
        internal set

    public var currencySymbol: MutPtr = currencySymbolCtorArg
        internal set

    public var monDecimalPoint: MutPtr = monDecimalPointCtorArg
        internal set

    public var monThousandsSep: MutPtr = monThousandsSepCtorArg
        internal set

    public var monGrouping: MutPtr = monGroupingCtorArg
        internal set

    public var positiveSign: MutPtr = positiveSignCtorArg
        internal set

    public var negativeSign: MutPtr = negativeSignCtorArg
        internal set

    public open fun clone(): Lconv = Lconv(decimalPoint, thousandsSep, grouping, intCurrSymbol, currencySymbol, monDecimalPoint, monThousandsSep, monGrouping, positiveSign, negativeSign, intFracDigits, fracDigits, pCsPrecedes, pSepBySpace, nCsPrecedes, nSepBySpace, pSignPosn, nSignPosn, intPCsPrecedes, intNCsPrecedes, intPSepBySpace, intNSepBySpace, intPSignPosn, intNSignPosn)

    override fun toString(): String = "Lconv(decimalPoint=$decimalPoint, thousandsSep=$thousandsSep, grouping=$grouping, intCurrSymbol=$intCurrSymbol, currencySymbol=$currencySymbol, monDecimalPoint=$monDecimalPoint, monThousandsSep=$monThousandsSep, monGrouping=$monGrouping, positiveSign=$positiveSign, negativeSign=$negativeSign, intFracDigits=$intFracDigits, fracDigits=$fracDigits, pCsPrecedes=$pCsPrecedes, pSepBySpace=$pSepBySpace, nCsPrecedes=$nCsPrecedes, nSepBySpace=$nSepBySpace, pSignPosn=$pSignPosn, nSignPosn=$nSignPosn, intPCsPrecedes=$intPCsPrecedes, intNCsPrecedes=$intNCsPrecedes, intPSepBySpace=$intPSepBySpace, intNSepBySpace=$intNSepBySpace, intPSignPosn=$intPSignPosn, intNSignPosn=$intNSignPosn)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Lconv> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Lconv",
                    fields =
                        listOf(
                            FieldSpec("decimalPoint", 8L, 8L),
                            FieldSpec("thousandsSep", 8L, 8L),
                            FieldSpec("grouping", 8L, 8L),
                            FieldSpec("intCurrSymbol", 8L, 8L),
                            FieldSpec("currencySymbol", 8L, 8L),
                            FieldSpec("monDecimalPoint", 8L, 8L),
                            FieldSpec("monThousandsSep", 8L, 8L),
                            FieldSpec("monGrouping", 8L, 8L),
                            FieldSpec("positiveSign", 8L, 8L),
                            FieldSpec("negativeSign", 8L, 8L),
                            FieldSpec("intFracDigits", 1L, 1L),
                            FieldSpec("fracDigits", 1L, 1L),
                            FieldSpec("pCsPrecedes", 1L, 1L),
                            FieldSpec("pSepBySpace", 1L, 1L),
                            FieldSpec("nCsPrecedes", 1L, 1L),
                            FieldSpec("nSepBySpace", 1L, 1L),
                            FieldSpec("pSignPosn", 1L, 1L),
                            FieldSpec("nSignPosn", 1L, 1L),
                            FieldSpec("intPCsPrecedes", 1L, 1L),
                            FieldSpec("intNCsPrecedes", 1L, 1L),
                            FieldSpec("intPSepBySpace", 1L, 1L),
                            FieldSpec("intNSepBySpace", 1L, 1L),
                            FieldSpec("intPSignPosn", 1L, 1L),
                            FieldSpec("intNSignPosn", 1L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Lconv(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 48L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 56L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 64L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 72L),
                        (PrimitiveLayouts.U8).readNative(addr + 80L),
                        (PrimitiveLayouts.U8).readNative(addr + 81L),
                        (PrimitiveLayouts.U8).readNative(addr + 82L),
                        (PrimitiveLayouts.U8).readNative(addr + 83L),
                        (PrimitiveLayouts.U8).readNative(addr + 84L),
                        (PrimitiveLayouts.U8).readNative(addr + 85L),
                        (PrimitiveLayouts.U8).readNative(addr + 86L),
                        (PrimitiveLayouts.U8).readNative(addr + 87L),
                        (PrimitiveLayouts.U8).readNative(addr + 88L),
                        (PrimitiveLayouts.U8).readNative(addr + 89L),
                        (PrimitiveLayouts.U8).readNative(addr + 90L),
                        (PrimitiveLayouts.U8).readNative(addr + 91L),
                        (PrimitiveLayouts.U8).readNative(addr + 92L),
                        (PrimitiveLayouts.U8).readNative(addr + 93L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.decimalPoint)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.thousandsSep)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.grouping)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.intCurrSymbol)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.currencySymbol)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.monDecimalPoint)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 48L, value.monThousandsSep)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 56L, value.monGrouping)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 64L, value.positiveSign)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 72L, value.negativeSign)
                    (PrimitiveLayouts.U8).writeNative(addr + 80L, value.intFracDigits)
                    (PrimitiveLayouts.U8).writeNative(addr + 81L, value.fracDigits)
                    (PrimitiveLayouts.U8).writeNative(addr + 82L, value.pCsPrecedes)
                    (PrimitiveLayouts.U8).writeNative(addr + 83L, value.pSepBySpace)
                    (PrimitiveLayouts.U8).writeNative(addr + 84L, value.nCsPrecedes)
                    (PrimitiveLayouts.U8).writeNative(addr + 85L, value.nSepBySpace)
                    (PrimitiveLayouts.U8).writeNative(addr + 86L, value.pSignPosn)
                    (PrimitiveLayouts.U8).writeNative(addr + 87L, value.nSignPosn)
                    (PrimitiveLayouts.U8).writeNative(addr + 88L, value.intPCsPrecedes)
                    (PrimitiveLayouts.U8).writeNative(addr + 89L, value.intNCsPrecedes)
                    (PrimitiveLayouts.U8).writeNative(addr + 90L, value.intPSepBySpace)
                    (PrimitiveLayouts.U8).writeNative(addr + 91L, value.intNSepBySpace)
                    (PrimitiveLayouts.U8).writeNative(addr + 92L, value.intPSignPosn)
                    (PrimitiveLayouts.U8).writeNative(addr + 93L, value.intNSignPosn)
                },
            )

        public fun typeLayout(): StructTypeLayout<Lconv> = TYPE_LAYOUT

        public operator fun invoke(
            decimalPoint: MutPtr,
            thousandsSep: MutPtr,
            grouping: MutPtr,
            intCurrSymbol: MutPtr,
            currencySymbol: MutPtr,
            monDecimalPoint: MutPtr,
            monThousandsSep: MutPtr,
            monGrouping: MutPtr,
            positiveSign: MutPtr,
            negativeSign: MutPtr,
            intFracDigits: CChar,
            fracDigits: CChar,
            pCsPrecedes: CChar,
            pSepBySpace: CChar,
            nCsPrecedes: CChar,
            nSepBySpace: CChar,
            pSignPosn: CChar,
            nSignPosn: CChar,
            intPCsPrecedes: CChar,
            intNCsPrecedes: CChar,
            intPSepBySpace: CChar,
            intNSepBySpace: CChar,
            intPSignPosn: CChar,
            intNSignPosn: CChar,
        ): Lconv =
            Lconv(
                decimalPointCtorArg = decimalPoint,
                thousandsSepCtorArg = thousandsSep,
                groupingCtorArg = grouping,
                intCurrSymbolCtorArg = intCurrSymbol,
                currencySymbolCtorArg = currencySymbol,
                monDecimalPointCtorArg = monDecimalPoint,
                monThousandsSepCtorArg = monThousandsSep,
                monGroupingCtorArg = monGrouping,
                positiveSignCtorArg = positiveSign,
                negativeSignCtorArg = negativeSign,
                intFracDigits = intFracDigits,
                fracDigits = fracDigits,
                pCsPrecedes = pCsPrecedes,
                pSepBySpace = pSepBySpace,
                nCsPrecedes = nCsPrecedes,
                nSepBySpace = nSepBySpace,
                pSignPosn = pSignPosn,
                nSignPosn = nSignPosn,
                intPCsPrecedes = intPCsPrecedes,
                intNCsPrecedes = intNCsPrecedes,
                intPSepBySpace = intPSepBySpace,
                intNSepBySpace = intNSepBySpace,
                intPSignPosn = intPSignPosn,
                intNSignPosn = intNSignPosn,
            )
    }
}

public open class Sockcred(
    public var scPid: PidT,
    public var scUid: UidT,
    public var scEuid: UidT,
    public var scGid: GidT,
    public var scEgid: GidT,
    public var scNgroups: CInt,
    public var scGroups: UIntArray,
) {
    public open fun clone(): Sockcred = Sockcred(scPid, scUid, scEuid, scGid, scEgid, scNgroups, scGroups)

    override fun toString(): String = "Sockcred(scPid=$scPid, scUid=$scUid, scEuid=$scEuid, scGid=$scGid, scEgid=$scEgid, scNgroups=$scNgroups, scGroups=$scGroups)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sockcred> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sockcred",
                    fields =
                        listOf(
                            FieldSpec("scPid", 4L, 4L),
                            FieldSpec("scUid", 4L, 4L),
                            FieldSpec("scEuid", 4L, 4L),
                            FieldSpec("scGid", 4L, 4L),
                            FieldSpec("scEgid", 4L, 4L),
                            FieldSpec("scNgroups", 4L, 4L),
                            FieldSpec("scGroups", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sockcred(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveArrayLayouts.uIntArray(1)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.scPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.scUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.scEuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.scGid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.scEgid)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.scNgroups)
                    (PrimitiveArrayLayouts.uIntArray(1)).writeNative(addr + 24L, value.scGroups)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sockcred> = TYPE_LAYOUT
    }
}

public open class Uucred(
    public var crUnused: CUshort,
    public var crUid: UidT,
    public var crGid: GidT,
    public var crNgroups: CShort,
    public var crGroups: UIntArray,
) {
    public open fun clone(): Uucred = Uucred(crUnused, crUid, crGid, crNgroups, crGroups)

    override fun toString(): String = "Uucred(crUnused=$crUnused, crUid=$crUid, crGid=$crGid, crNgroups=$crNgroups, crGroups=$crGroups)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Uucred> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Uucred",
                    fields =
                        listOf(
                            FieldSpec("crUnused", 2L, 2L),
                            FieldSpec("crUid", 4L, 4L),
                            FieldSpec("crGid", 4L, 4L),
                            FieldSpec("crNgroups", 2L, 2L),
                            FieldSpec("crGroups", ((NGROUPS_MAX).toLong() * (PrimitiveLayouts.U32).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Uucred(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.I16).readNative(addr + 12L),
                        (PrimitiveArrayLayouts.uIntArray(NGROUPS_MAX)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.crUnused)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.crUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.crGid)
                    (PrimitiveLayouts.I16).writeNative(addr + 12L, value.crNgroups)
                    (PrimitiveArrayLayouts.uIntArray(NGROUPS_MAX)).writeNative(addr + 16L, value.crGroups)
                },
            )

        public fun typeLayout(): StructTypeLayout<Uucred> = TYPE_LAYOUT
    }
}

public open class Unpcbid(
    public var unpPid: PidT,
    public var unpEuid: UidT,
    public var unpEgid: GidT,
) {
    public open fun clone(): Unpcbid = Unpcbid(unpPid, unpEuid, unpEgid)

    override fun toString(): String = "Unpcbid(unpPid=$unpPid, unpEuid=$unpEuid, unpEgid=$unpEgid)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Unpcbid> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Unpcbid",
                    fields =
                        listOf(
                            FieldSpec("unpPid", 4L, 4L),
                            FieldSpec("unpEuid", 4L, 4L),
                            FieldSpec("unpEgid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Unpcbid(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.unpPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.unpEuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.unpEgid)
                },
            )

        public fun typeLayout(): StructTypeLayout<Unpcbid> = TYPE_LAYOUT
    }
}

public open class SockaddrDl(
    public var sdlLen: CUchar,
    public var sdlFamily: CUchar,
    public var sdlIndex: CUshort,
    public var sdlType: UByte,
    public var sdlNlen: UByte,
    public var sdlAlen: UByte,
    public var sdlSlen: UByte,
    public var sdlData: UByteArray,
) {
    public open fun clone(): SockaddrDl = SockaddrDl(sdlLen, sdlFamily, sdlIndex, sdlType, sdlNlen, sdlAlen, sdlSlen, sdlData)

    override fun toString(): String = "SockaddrDl(sdlLen=$sdlLen, sdlFamily=$sdlFamily, sdlIndex=$sdlIndex, sdlType=$sdlType, sdlNlen=$sdlNlen, sdlAlen=$sdlAlen, sdlSlen=$sdlSlen, sdlData=$sdlData)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrDl> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrDl",
                    fields =
                        listOf(
                            FieldSpec("sdlLen", 1L, 1L),
                            FieldSpec("sdlFamily", 1L, 1L),
                            FieldSpec("sdlIndex", 2L, 2L),
                            FieldSpec("sdlType", 1L, 1L),
                            FieldSpec("sdlNlen", 1L, 1L),
                            FieldSpec("sdlAlen", 1L, 1L),
                            FieldSpec("sdlSlen", 1L, 1L),
                            FieldSpec("sdlData", 24L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrDl(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U8).readNative(addr + 4L),
                        (PrimitiveLayouts.U8).readNative(addr + 5L),
                        (PrimitiveLayouts.U8).readNative(addr + 6L),
                        (PrimitiveLayouts.U8).readNative(addr + 7L),
                        (PrimitiveArrayLayouts.uByteArray(24)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.sdlLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.sdlFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sdlIndex)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.sdlType)
                    (PrimitiveLayouts.U8).writeNative(addr + 5L, value.sdlNlen)
                    (PrimitiveLayouts.U8).writeNative(addr + 6L, value.sdlAlen)
                    (PrimitiveLayouts.U8).writeNative(addr + 7L, value.sdlSlen)
                    (PrimitiveArrayLayouts.uByteArray(24)).writeNative(addr + 8L, value.sdlData)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrDl> = TYPE_LAYOUT
    }
}

public open class ShmidDs internal constructor(
    public var shmPerm: IpcPerm,
    public var shmSegsz: SizeT,
    public var shmLpid: PidT,
    public var shmCpid: PidT,
    public var shmNattch: ShmattT,
    public var shmAtime: TimeT,
    public var shmDtime: TimeT,
    public var shmCtime: TimeT,
    shmInternalCtorArg: MutPtr,
) {
    public var shmInternal: MutPtr = shmInternalCtorArg
        internal set

    public open fun clone(): ShmidDs = ShmidDs(shmPerm, shmSegsz, shmLpid, shmCpid, shmNattch, shmAtime, shmDtime, shmCtime, shmInternal)

    override fun toString(): String = "ShmidDs(shmPerm=$shmPerm, shmSegsz=$shmSegsz, shmLpid=$shmLpid, shmCpid=$shmCpid, shmNattch=$shmNattch, shmAtime=$shmAtime, shmDtime=$shmDtime, shmCtime=$shmCtime, shmInternal=$shmInternal)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmidDs",
                    fields =
                        listOf(
                            FieldSpec("shmPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("shmSegsz", 8L, 8L),
                            FieldSpec("shmLpid", 4L, 4L),
                            FieldSpec("shmCpid", 4L, 4L),
                            FieldSpec("shmNattch", 4L, 4L),
                            FieldSpec("shmAtime", 8L, 8L),
                            FieldSpec("shmDtime", 8L, 8L),
                            FieldSpec("shmCtime", 8L, 8L),
                            FieldSpec("shmInternal", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ShmidDs(
                        (IpcPerm.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmInternal")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm"), value.shmPerm)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz"), value.shmSegsz)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid"), value.shmLpid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid"), value.shmCpid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch"), value.shmNattch)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime"), value.shmAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime"), value.shmDtime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime"), value.shmCtime)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmInternal"), value.shmInternal)
                },
            )

        public fun typeLayout(): StructTypeLayout<ShmidDs> = TYPE_LAYOUT

        public operator fun invoke(
            shmPerm: IpcPerm,
            shmSegsz: SizeT,
            shmLpid: PidT,
            shmCpid: PidT,
            shmNattch: ShmattT,
            shmAtime: TimeT,
            shmDtime: TimeT,
            shmCtime: TimeT,
            shmInternal: MutPtr,
        ): ShmidDs =
            ShmidDs(
                shmPerm = shmPerm,
                shmSegsz = shmSegsz,
                shmLpid = shmLpid,
                shmCpid = shmCpid,
                shmNattch = shmNattch,
                shmAtime = shmAtime,
                shmDtime = shmDtime,
                shmCtime = shmCtime,
                shmInternalCtorArg = shmInternal,
            )
    }
}

// elf.h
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

    override fun toString(): String = "Elf32Phdr(pType=$pType, pOffset=$pOffset, pVaddr=$pVaddr, pPaddr=$pPaddr, pFilesz=$pFilesz, pMemsz=$pMemsz, pFlags=$pFlags, pAlign=$pAlign)"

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

    override fun toString(): String = "Elf64Phdr(pType=$pType, pFlags=$pFlags, pOffset=$pOffset, pVaddr=$pVaddr, pPaddr=$pPaddr, pFilesz=$pFilesz, pMemsz=$pMemsz, pAlign=$pAlign)"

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

public open class Aux32Info(
    public var aType: Elf32Word,
    public var aV: Elf32Word,
) {
    public open fun clone(): Aux32Info = Aux32Info(aType, aV)

    override fun toString(): String = "Aux32Info(aType=$aType, aV=$aV)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Aux32Info> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Aux32Info",
                    fields =
                        listOf(
                            FieldSpec("aType", 4L, 4L),
                            FieldSpec("aV", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Aux32Info(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.aType)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.aV)
                },
            )

        public fun typeLayout(): StructTypeLayout<Aux32Info> = TYPE_LAYOUT
    }
}

public open class Aux64Info(
    public var aType: Elf64Word,
    public var aV: Elf64Xword,
) {
    public open fun clone(): Aux64Info = Aux64Info(aType, aV)

    override fun toString(): String = "Aux64Info(aType=$aType, aV=$aV)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Aux64Info> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Aux64Info",
                    fields =
                        listOf(
                            FieldSpec("aType", 4L, 4L),
                            FieldSpec("aV", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Aux64Info(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.aType)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.aV)
                },
            )

        public fun typeLayout(): StructTypeLayout<Aux64Info> = TYPE_LAYOUT
    }
}

// link.h
public open class DlPhdrInfo internal constructor(
    public var dlpiAddr: ElfAddr,
    dlpiNameCtorArg: ConstPtr,
    dlpiPhdrCtorArg: ConstPtr,
    public var dlpiPhnum: ElfHalf,
    public var dlpiAdds: CUlonglong,
    public var dlpiSubs: CUlonglong,
    public var dlpiTlsModid: Int,
    dlpiTlsDataCtorArg: MutPtr,
) {
    public var dlpiName: ConstPtr = dlpiNameCtorArg
        internal set

    public var dlpiPhdr: ConstPtr = dlpiPhdrCtorArg
        internal set

    public var dlpiTlsData: MutPtr = dlpiTlsDataCtorArg
        internal set

    public open fun clone(): DlPhdrInfo = DlPhdrInfo(dlpiAddr, dlpiName, dlpiPhdr, dlpiPhnum, dlpiAdds, dlpiSubs, dlpiTlsModid, dlpiTlsData)

    override fun toString(): String = "DlPhdrInfo(dlpiAddr=$dlpiAddr, dlpiName=$dlpiName, dlpiPhdr=$dlpiPhdr, dlpiPhnum=$dlpiPhnum, dlpiAdds=$dlpiAdds, dlpiSubs=$dlpiSubs, dlpiTlsModid=$dlpiTlsModid, dlpiTlsData=$dlpiTlsData)"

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
                            FieldSpec("dlpiTlsModid", 4L, 4L),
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
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.USIZE32).readNative(addr + 48L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 56L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dlpiAddr)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 8L, value.dlpiName)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 16L, value.dlpiPhdr)
                    (PrimitiveLayouts.U16).writeNative(addr + 24L, value.dlpiPhnum)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.dlpiAdds)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.dlpiSubs)
                    (PrimitiveLayouts.USIZE32).writeNative(addr + 48L, value.dlpiTlsModid)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 56L, value.dlpiTlsData)
                },
            )

        public fun typeLayout(): StructTypeLayout<DlPhdrInfo> = TYPE_LAYOUT

        public operator fun invoke(
            dlpiAddr: ElfAddr,
            dlpiName: ConstPtr,
            dlpiPhdr: ConstPtr,
            dlpiPhnum: ElfHalf,
            dlpiAdds: CUlonglong,
            dlpiSubs: CUlonglong,
            dlpiTlsModid: Int,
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

public open class AcceptFilterArg(
    public var afName: UByteArray,
    public var afArg: UByteArray,
) {
    public open fun clone(): AcceptFilterArg = AcceptFilterArg(afName, afArg)

    override fun toString(): String = "AcceptFilterArg(afName=$afName, afArg=$afArg)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<AcceptFilterArg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "AcceptFilterArg",
                    fields =
                        listOf(
                            FieldSpec("afName", 16L, 1L),
                            FieldSpec("afArg", ((256 - 16).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    AcceptFilterArg(
                        (PrimitiveArrayLayouts.uByteArray(16)).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray((256 - 16).toInt())).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(16)).writeNative(addr, value.afName)
                    (PrimitiveArrayLayouts.uByteArray((256 - 16).toInt())).writeNative(addr + 16L, value.afArg)
                },
            )

        public fun typeLayout(): StructTypeLayout<AcceptFilterArg> = TYPE_LAYOUT
    }
}

public open class KiSigsetT(
    public var bits: UIntArray,
) {
    public open fun clone(): KiSigsetT = KiSigsetT(bits)

    override fun toString(): String = "KiSigsetT(bits=$bits)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<KiSigsetT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "KiSigsetT",
                    fields =
                        listOf(
                            FieldSpec("bits", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    KiSigsetT(
                        (PrimitiveArrayLayouts.uIntArray(4)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(4)).writeNative(addr, value.bits)
                },
            )

        public fun typeLayout(): StructTypeLayout<KiSigsetT> = TYPE_LAYOUT
    }
}

public open class KinfoProc2(
    public var pForw: ULong,
    public var pBack: ULong,
    public var pPaddr: ULong,
    public var pAddr: ULong,
    public var pFd: ULong,
    public var pCwdi: ULong,
    public var pStats: ULong,
    public var pLimit: ULong,
    public var pVmspace: ULong,
    public var pSigacts: ULong,
    public var pSess: ULong,
    public var pTsess: ULong,
    public var pRu: ULong,
    public var pEflag: Int,
    public var pExitsig: Int,
    public var pFlag: Int,
    public var pPid: Int,
    public var pPpid: Int,
    public var pSid: Int,
    public var pPgid: Int,
    public var pTpgid: Int,
    public var pUid: UInt,
    public var pRuid: UInt,
    public var pGid: UInt,
    public var pRgid: UInt,
    public var pGroups: UIntArray,
    public var pNgroups: Short,
    public var pJobc: Short,
    public var pTdev: UInt,
    public var pEstcpu: UInt,
    public var pRtimeSec: UInt,
    public var pRtimeUsec: UInt,
    public var pCpticks: Int,
    public var pPctcpu: UInt,
    public var pSwtime: UInt,
    public var pSlptime: UInt,
    public var pSchedflags: Int,
    public var pUticks: ULong,
    public var pSticks: ULong,
    public var pIticks: ULong,
    public var pTracep: ULong,
    public var pTraceflag: Int,
    public var pHoldcnt: Int,
    public var pSiglist: KiSigsetT,
    public var pSigmask: KiSigsetT,
    public var pSigignore: KiSigsetT,
    public var pSigcatch: KiSigsetT,
    public var pStat: Byte,
    public var pPriority: UByte,
    public var pUsrpri: UByte,
    public var pNice: UByte,
    public var pXstat: UShort,
    public var pAcflag: UShort,
    public var pComm: UByteArray,
    public var pWmesg: UByteArray,
    public var pWchan: ULong,
    public var pLogin: UByteArray,
    public var pVmRssize: Int,
    public var pVmTsize: Int,
    public var pVmDsize: Int,
    public var pVmSsize: Int,
    public var pUvalid: Long,
    public var pUstartSec: UInt,
    public var pUstartUsec: UInt,
    public var pUutimeSec: UInt,
    public var pUutimeUsec: UInt,
    public var pUstimeSec: UInt,
    public var pUstimeUsec: UInt,
    public var pUruMaxrss: ULong,
    public var pUruIxrss: ULong,
    public var pUruIdrss: ULong,
    public var pUruIsrss: ULong,
    public var pUruMinflt: ULong,
    public var pUruMajflt: ULong,
    public var pUruNswap: ULong,
    public var pUruInblock: ULong,
    public var pUruOublock: ULong,
    public var pUruMsgsnd: ULong,
    public var pUruMsgrcv: ULong,
    public var pUruNsignals: ULong,
    public var pUruNvcsw: ULong,
    public var pUruNivcsw: ULong,
    public var pUctimeSec: UInt,
    public var pUctimeUsec: UInt,
    public var pCpuid: ULong,
    public var pRealflag: ULong,
    public var pNlwps: ULong,
    public var pNrlwps: ULong,
    public var pRealstat: ULong,
    public var pSvuid: UInt,
    public var pSvgid: UInt,
    public var pEname: UByteArray,
    public var pVmVsize: Long,
    public var pVmMsize: Long,
) {
    public open fun clone(): KinfoProc2 = KinfoProc2(pForw, pBack, pPaddr, pAddr, pFd, pCwdi, pStats, pLimit, pVmspace, pSigacts, pSess, pTsess, pRu, pEflag, pExitsig, pFlag, pPid, pPpid, pSid, pPgid, pTpgid, pUid, pRuid, pGid, pRgid, pGroups, pNgroups, pJobc, pTdev, pEstcpu, pRtimeSec, pRtimeUsec, pCpticks, pPctcpu, pSwtime, pSlptime, pSchedflags, pUticks, pSticks, pIticks, pTracep, pTraceflag, pHoldcnt, pSiglist, pSigmask, pSigignore, pSigcatch, pStat, pPriority, pUsrpri, pNice, pXstat, pAcflag, pComm, pWmesg, pWchan, pLogin, pVmRssize, pVmTsize, pVmDsize, pVmSsize, pUvalid, pUstartSec, pUstartUsec, pUutimeSec, pUutimeUsec, pUstimeSec, pUstimeUsec, pUruMaxrss, pUruIxrss, pUruIdrss, pUruIsrss, pUruMinflt, pUruMajflt, pUruNswap, pUruInblock, pUruOublock, pUruMsgsnd, pUruMsgrcv, pUruNsignals, pUruNvcsw, pUruNivcsw, pUctimeSec, pUctimeUsec, pCpuid, pRealflag, pNlwps, pNrlwps, pRealstat, pSvuid, pSvgid, pEname, pVmVsize, pVmMsize)

    override fun toString(): String = "KinfoProc2(pForw=$pForw, pBack=$pBack, pPaddr=$pPaddr, pAddr=$pAddr, pFd=$pFd, pCwdi=$pCwdi, pStats=$pStats, pLimit=$pLimit, pVmspace=$pVmspace, pSigacts=$pSigacts, pSess=$pSess, pTsess=$pTsess, pRu=$pRu, pEflag=$pEflag, pExitsig=$pExitsig, pFlag=$pFlag, pPid=$pPid, pPpid=$pPpid, pSid=$pSid, pPgid=$pPgid, pTpgid=$pTpgid, pUid=$pUid, pRuid=$pRuid, pGid=$pGid, pRgid=$pRgid, pGroups=$pGroups, pNgroups=$pNgroups, pJobc=$pJobc, pTdev=$pTdev, pEstcpu=$pEstcpu, pRtimeSec=$pRtimeSec, pRtimeUsec=$pRtimeUsec, pCpticks=$pCpticks, pPctcpu=$pPctcpu, pSwtime=$pSwtime, pSlptime=$pSlptime, pSchedflags=$pSchedflags, pUticks=$pUticks, pSticks=$pSticks, pIticks=$pIticks, pTracep=$pTracep, pTraceflag=$pTraceflag, pHoldcnt=$pHoldcnt, pSiglist=$pSiglist, pSigmask=$pSigmask, pSigignore=$pSigignore, pSigcatch=$pSigcatch, pStat=$pStat, pPriority=$pPriority, pUsrpri=$pUsrpri, pNice=$pNice, pXstat=$pXstat, pAcflag=$pAcflag, pComm=$pComm, pWmesg=$pWmesg, pWchan=$pWchan, pLogin=$pLogin, pVmRssize=$pVmRssize, pVmTsize=$pVmTsize, pVmDsize=$pVmDsize, pVmSsize=$pVmSsize, pUvalid=$pUvalid, pUstartSec=$pUstartSec, pUstartUsec=$pUstartUsec, pUutimeSec=$pUutimeSec, pUutimeUsec=$pUutimeUsec, pUstimeSec=$pUstimeSec, pUstimeUsec=$pUstimeUsec, pUruMaxrss=$pUruMaxrss, pUruIxrss=$pUruIxrss, pUruIdrss=$pUruIdrss, pUruIsrss=$pUruIsrss, pUruMinflt=$pUruMinflt, pUruMajflt=$pUruMajflt, pUruNswap=$pUruNswap, pUruInblock=$pUruInblock, pUruOublock=$pUruOublock, pUruMsgsnd=$pUruMsgsnd, pUruMsgrcv=$pUruMsgrcv, pUruNsignals=$pUruNsignals, pUruNvcsw=$pUruNvcsw, pUruNivcsw=$pUruNivcsw, pUctimeSec=$pUctimeSec, pUctimeUsec=$pUctimeUsec, pCpuid=$pCpuid, pRealflag=$pRealflag, pNlwps=$pNlwps, pNrlwps=$pNrlwps, pRealstat=$pRealstat, pSvuid=$pSvuid, pSvgid=$pSvgid, pEname=$pEname, pVmVsize=$pVmVsize, pVmMsize=$pVmMsize)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<KinfoProc2> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "KinfoProc2",
                    fields =
                        listOf(
                            FieldSpec("pForw", 8L, 8L),
                            FieldSpec("pBack", 8L, 8L),
                            FieldSpec("pPaddr", 8L, 8L),
                            FieldSpec("pAddr", 8L, 8L),
                            FieldSpec("pFd", 8L, 8L),
                            FieldSpec("pCwdi", 8L, 8L),
                            FieldSpec("pStats", 8L, 8L),
                            FieldSpec("pLimit", 8L, 8L),
                            FieldSpec("pVmspace", 8L, 8L),
                            FieldSpec("pSigacts", 8L, 8L),
                            FieldSpec("pSess", 8L, 8L),
                            FieldSpec("pTsess", 8L, 8L),
                            FieldSpec("pRu", 8L, 8L),
                            FieldSpec("pEflag", 4L, 4L),
                            FieldSpec("pExitsig", 4L, 4L),
                            FieldSpec("pFlag", 4L, 4L),
                            FieldSpec("pPid", 4L, 4L),
                            FieldSpec("pPpid", 4L, 4L),
                            FieldSpec("pSid", 4L, 4L),
                            FieldSpec("pPgid", 4L, 4L),
                            FieldSpec("pTpgid", 4L, 4L),
                            FieldSpec("pUid", 4L, 4L),
                            FieldSpec("pRuid", 4L, 4L),
                            FieldSpec("pGid", 4L, 4L),
                            FieldSpec("pRgid", 4L, 4L),
                            FieldSpec("pGroups", ((KI_NGROUPS).toLong() * (PrimitiveLayouts.U32).strideBytes), 4L),
                            FieldSpec("pNgroups", 2L, 2L),
                            FieldSpec("pJobc", 2L, 2L),
                            FieldSpec("pTdev", 4L, 4L),
                            FieldSpec("pEstcpu", 4L, 4L),
                            FieldSpec("pRtimeSec", 4L, 4L),
                            FieldSpec("pRtimeUsec", 4L, 4L),
                            FieldSpec("pCpticks", 4L, 4L),
                            FieldSpec("pPctcpu", 4L, 4L),
                            FieldSpec("pSwtime", 4L, 4L),
                            FieldSpec("pSlptime", 4L, 4L),
                            FieldSpec("pSchedflags", 4L, 4L),
                            FieldSpec("pUticks", 8L, 8L),
                            FieldSpec("pSticks", 8L, 8L),
                            FieldSpec("pIticks", 8L, 8L),
                            FieldSpec("pTracep", 8L, 8L),
                            FieldSpec("pTraceflag", 4L, 4L),
                            FieldSpec("pHoldcnt", 4L, 4L),
                            FieldSpec("pSiglist", 16L, 4L),
                            FieldSpec("pSigmask", 16L, 4L),
                            FieldSpec("pSigignore", 16L, 4L),
                            FieldSpec("pSigcatch", 16L, 4L),
                            FieldSpec("pStat", 1L, 1L),
                            FieldSpec("pPriority", 1L, 1L),
                            FieldSpec("pUsrpri", 1L, 1L),
                            FieldSpec("pNice", 1L, 1L),
                            FieldSpec("pXstat", 2L, 2L),
                            FieldSpec("pAcflag", 2L, 2L),
                            FieldSpec("pComm", ((KI_MAXCOMLEN).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("pWmesg", ((KI_WMESGLEN).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("pWchan", 8L, 8L),
                            FieldSpec("pLogin", ((KI_MAXLOGNAME).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("pVmRssize", 4L, 4L),
                            FieldSpec("pVmTsize", 4L, 4L),
                            FieldSpec("pVmDsize", 4L, 4L),
                            FieldSpec("pVmSsize", 4L, 4L),
                            FieldSpec("pUvalid", 8L, 8L),
                            FieldSpec("pUstartSec", 4L, 4L),
                            FieldSpec("pUstartUsec", 4L, 4L),
                            FieldSpec("pUutimeSec", 4L, 4L),
                            FieldSpec("pUutimeUsec", 4L, 4L),
                            FieldSpec("pUstimeSec", 4L, 4L),
                            FieldSpec("pUstimeUsec", 4L, 4L),
                            FieldSpec("pUruMaxrss", 8L, 8L),
                            FieldSpec("pUruIxrss", 8L, 8L),
                            FieldSpec("pUruIdrss", 8L, 8L),
                            FieldSpec("pUruIsrss", 8L, 8L),
                            FieldSpec("pUruMinflt", 8L, 8L),
                            FieldSpec("pUruMajflt", 8L, 8L),
                            FieldSpec("pUruNswap", 8L, 8L),
                            FieldSpec("pUruInblock", 8L, 8L),
                            FieldSpec("pUruOublock", 8L, 8L),
                            FieldSpec("pUruMsgsnd", 8L, 8L),
                            FieldSpec("pUruMsgrcv", 8L, 8L),
                            FieldSpec("pUruNsignals", 8L, 8L),
                            FieldSpec("pUruNvcsw", 8L, 8L),
                            FieldSpec("pUruNivcsw", 8L, 8L),
                            FieldSpec("pUctimeSec", 4L, 4L),
                            FieldSpec("pUctimeUsec", 4L, 4L),
                            FieldSpec("pCpuid", 8L, 8L),
                            FieldSpec("pRealflag", 8L, 8L),
                            FieldSpec("pNlwps", 8L, 8L),
                            FieldSpec("pNrlwps", 8L, 8L),
                            FieldSpec("pRealstat", 8L, 8L),
                            FieldSpec("pSvuid", 4L, 4L),
                            FieldSpec("pSvgid", 4L, 4L),
                            FieldSpec("pEname", ((KI_MAXEMULLEN).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("pVmVsize", 8L, 8L),
                            FieldSpec("pVmMsize", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    KinfoProc2(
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
                        (PrimitiveLayouts.I32).readNative(addr + 104L),
                        (PrimitiveLayouts.I32).readNative(addr + 108L),
                        (PrimitiveLayouts.I32).readNative(addr + 112L),
                        (PrimitiveLayouts.I32).readNative(addr + 116L),
                        (PrimitiveLayouts.I32).readNative(addr + 120L),
                        (PrimitiveLayouts.I32).readNative(addr + 124L),
                        (PrimitiveLayouts.I32).readNative(addr + 128L),
                        (PrimitiveLayouts.I32).readNative(addr + 132L),
                        (PrimitiveLayouts.U32).readNative(addr + 136L),
                        (PrimitiveLayouts.U32).readNative(addr + 140L),
                        (PrimitiveLayouts.U32).readNative(addr + 144L),
                        (PrimitiveLayouts.U32).readNative(addr + 148L),
                        (PrimitiveArrayLayouts.uIntArray(KI_NGROUPS)).readNative(addr + 152L),
                        (PrimitiveLayouts.I16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pNgroups")),
                        (PrimitiveLayouts.I16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pJobc")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pTdev")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pEstcpu")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pRtimeSec")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pRtimeUsec")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pCpticks")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pPctcpu")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSwtime")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSlptime")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSchedflags")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUticks")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSticks")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pIticks")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pTracep")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pTraceflag")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pHoldcnt")),
                        (KiSigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSiglist")),
                        (KiSigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSigmask")),
                        (KiSigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSigignore")),
                        (KiSigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSigcatch")),
                        (PrimitiveLayouts.I8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pStat")),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pPriority")),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUsrpri")),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pNice")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pXstat")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pAcflag")),
                        (PrimitiveArrayLayouts.uByteArray(KI_MAXCOMLEN)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pComm")),
                        (PrimitiveArrayLayouts.uByteArray(KI_WMESGLEN)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pWmesg")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pWchan")),
                        (PrimitiveArrayLayouts.uByteArray(KI_MAXLOGNAME)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pLogin")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVmRssize")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVmTsize")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVmDsize")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVmSsize")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUvalid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUstartSec")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUstartUsec")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUutimeSec")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUutimeUsec")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUstimeSec")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUstimeUsec")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruMaxrss")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruIxrss")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruIdrss")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruIsrss")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruMinflt")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruMajflt")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruNswap")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruInblock")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruOublock")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruMsgsnd")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruMsgrcv")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruNsignals")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruNvcsw")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruNivcsw")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUctimeSec")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUctimeUsec")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pCpuid")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pRealflag")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pNlwps")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pNrlwps")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pRealstat")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSvuid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSvgid")),
                        (PrimitiveArrayLayouts.uByteArray(KI_MAXEMULLEN)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pEname")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVmVsize")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVmMsize")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.pForw)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.pBack)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.pPaddr)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.pAddr)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.pFd)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.pCwdi)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.pStats)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.pLimit)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.pVmspace)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.pSigacts)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.pSess)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.pTsess)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.pRu)
                    (PrimitiveLayouts.I32).writeNative(addr + 104L, value.pEflag)
                    (PrimitiveLayouts.I32).writeNative(addr + 108L, value.pExitsig)
                    (PrimitiveLayouts.I32).writeNative(addr + 112L, value.pFlag)
                    (PrimitiveLayouts.I32).writeNative(addr + 116L, value.pPid)
                    (PrimitiveLayouts.I32).writeNative(addr + 120L, value.pPpid)
                    (PrimitiveLayouts.I32).writeNative(addr + 124L, value.pSid)
                    (PrimitiveLayouts.I32).writeNative(addr + 128L, value.pPgid)
                    (PrimitiveLayouts.I32).writeNative(addr + 132L, value.pTpgid)
                    (PrimitiveLayouts.U32).writeNative(addr + 136L, value.pUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 140L, value.pRuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 144L, value.pGid)
                    (PrimitiveLayouts.U32).writeNative(addr + 148L, value.pRgid)
                    (PrimitiveArrayLayouts.uIntArray(KI_NGROUPS)).writeNative(addr + 152L, value.pGroups)
                    (PrimitiveLayouts.I16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pNgroups"), value.pNgroups)
                    (PrimitiveLayouts.I16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pJobc"), value.pJobc)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pTdev"), value.pTdev)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pEstcpu"), value.pEstcpu)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pRtimeSec"), value.pRtimeSec)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pRtimeUsec"), value.pRtimeUsec)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pCpticks"), value.pCpticks)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pPctcpu"), value.pPctcpu)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSwtime"), value.pSwtime)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSlptime"), value.pSlptime)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSchedflags"), value.pSchedflags)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUticks"), value.pUticks)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSticks"), value.pSticks)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pIticks"), value.pIticks)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pTracep"), value.pTracep)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pTraceflag"), value.pTraceflag)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pHoldcnt"), value.pHoldcnt)
                    (KiSigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSiglist"), value.pSiglist)
                    (KiSigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSigmask"), value.pSigmask)
                    (KiSigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSigignore"), value.pSigignore)
                    (KiSigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSigcatch"), value.pSigcatch)
                    (PrimitiveLayouts.I8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pStat"), value.pStat)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pPriority"), value.pPriority)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUsrpri"), value.pUsrpri)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pNice"), value.pNice)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pXstat"), value.pXstat)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pAcflag"), value.pAcflag)
                    (PrimitiveArrayLayouts.uByteArray(KI_MAXCOMLEN)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pComm"), value.pComm)
                    (PrimitiveArrayLayouts.uByteArray(KI_WMESGLEN)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pWmesg"), value.pWmesg)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pWchan"), value.pWchan)
                    (PrimitiveArrayLayouts.uByteArray(KI_MAXLOGNAME)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pLogin"), value.pLogin)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVmRssize"), value.pVmRssize)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVmTsize"), value.pVmTsize)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVmDsize"), value.pVmDsize)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVmSsize"), value.pVmSsize)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUvalid"), value.pUvalid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUstartSec"), value.pUstartSec)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUstartUsec"), value.pUstartUsec)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUutimeSec"), value.pUutimeSec)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUutimeUsec"), value.pUutimeUsec)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUstimeSec"), value.pUstimeSec)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUstimeUsec"), value.pUstimeUsec)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruMaxrss"), value.pUruMaxrss)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruIxrss"), value.pUruIxrss)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruIdrss"), value.pUruIdrss)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruIsrss"), value.pUruIsrss)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruMinflt"), value.pUruMinflt)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruMajflt"), value.pUruMajflt)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruNswap"), value.pUruNswap)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruInblock"), value.pUruInblock)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruOublock"), value.pUruOublock)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruMsgsnd"), value.pUruMsgsnd)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruMsgrcv"), value.pUruMsgrcv)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruNsignals"), value.pUruNsignals)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruNvcsw"), value.pUruNvcsw)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruNivcsw"), value.pUruNivcsw)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUctimeSec"), value.pUctimeSec)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUctimeUsec"), value.pUctimeUsec)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pCpuid"), value.pCpuid)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pRealflag"), value.pRealflag)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pNlwps"), value.pNlwps)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pNrlwps"), value.pNrlwps)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pRealstat"), value.pRealstat)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSvuid"), value.pSvuid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSvgid"), value.pSvgid)
                    (PrimitiveArrayLayouts.uByteArray(KI_MAXEMULLEN)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pEname"), value.pEname)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVmVsize"), value.pVmVsize)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVmMsize"), value.pVmMsize)
                },
            )

        public fun typeLayout(): StructTypeLayout<KinfoProc2> = TYPE_LAYOUT
    }
}

public open class KinfoLwp(
    public var lForw: ULong,
    public var lBack: ULong,
    public var lLaddr: ULong,
    public var lAddr: ULong,
    public var lLid: Int,
    public var lFlag: Int,
    public var lSwtime: UInt,
    public var lSlptime: UInt,
    public var lSchedflags: Int,
    public var lHoldcnt: Int,
    public var lPriority: UByte,
    public var lUsrpri: UByte,
    public var lStat: Byte,
    public var lPad1: Byte,
    public var lPad2: Int,
    public var lWmesg: UByteArray,
    public var lWchan: ULong,
    public var lCpuid: ULong,
    public var lRtimeSec: UInt,
    public var lRtimeUsec: UInt,
    public var lCpticks: UInt,
    public var lPctcpu: UInt,
    public var lPid: UInt,
    public var lName: UByteArray,
) {
    public open fun clone(): KinfoLwp = KinfoLwp(lForw, lBack, lLaddr, lAddr, lLid, lFlag, lSwtime, lSlptime, lSchedflags, lHoldcnt, lPriority, lUsrpri, lStat, lPad1, lPad2, lWmesg, lWchan, lCpuid, lRtimeSec, lRtimeUsec, lCpticks, lPctcpu, lPid, lName)

    override fun toString(): String = "KinfoLwp(lForw=$lForw, lBack=$lBack, lLaddr=$lLaddr, lAddr=$lAddr, lLid=$lLid, lFlag=$lFlag, lSwtime=$lSwtime, lSlptime=$lSlptime, lSchedflags=$lSchedflags, lHoldcnt=$lHoldcnt, lPriority=$lPriority, lUsrpri=$lUsrpri, lStat=$lStat, lPad1=$lPad1, lPad2=$lPad2, lWmesg=$lWmesg, lWchan=$lWchan, lCpuid=$lCpuid, lRtimeSec=$lRtimeSec, lRtimeUsec=$lRtimeUsec, lCpticks=$lCpticks, lPctcpu=$lPctcpu, lPid=$lPid, lName=$lName)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<KinfoLwp> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "KinfoLwp",
                    fields =
                        listOf(
                            FieldSpec("lForw", 8L, 8L),
                            FieldSpec("lBack", 8L, 8L),
                            FieldSpec("lLaddr", 8L, 8L),
                            FieldSpec("lAddr", 8L, 8L),
                            FieldSpec("lLid", 4L, 4L),
                            FieldSpec("lFlag", 4L, 4L),
                            FieldSpec("lSwtime", 4L, 4L),
                            FieldSpec("lSlptime", 4L, 4L),
                            FieldSpec("lSchedflags", 4L, 4L),
                            FieldSpec("lHoldcnt", 4L, 4L),
                            FieldSpec("lPriority", 1L, 1L),
                            FieldSpec("lUsrpri", 1L, 1L),
                            FieldSpec("lStat", 1L, 1L),
                            FieldSpec("lPad1", 1L, 1L),
                            FieldSpec("lPad2", 4L, 4L),
                            FieldSpec("lWmesg", ((KI_WMESGLEN).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("lWchan", 8L, 8L),
                            FieldSpec("lCpuid", 8L, 8L),
                            FieldSpec("lRtimeSec", 4L, 4L),
                            FieldSpec("lRtimeUsec", 4L, 4L),
                            FieldSpec("lCpticks", 4L, 4L),
                            FieldSpec("lPctcpu", 4L, 4L),
                            FieldSpec("lPid", 4L, 4L),
                            FieldSpec("lName", ((KI_LNAMELEN).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    KinfoLwp(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + 32L),
                        (PrimitiveLayouts.I32).readNative(addr + 36L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 44L),
                        (PrimitiveLayouts.I32).readNative(addr + 48L),
                        (PrimitiveLayouts.I32).readNative(addr + 52L),
                        (PrimitiveLayouts.U8).readNative(addr + 56L),
                        (PrimitiveLayouts.U8).readNative(addr + 57L),
                        (PrimitiveLayouts.I8).readNative(addr + 58L),
                        (PrimitiveLayouts.I8).readNative(addr + 59L),
                        (PrimitiveLayouts.I32).readNative(addr + 60L),
                        (PrimitiveArrayLayouts.uByteArray(KI_WMESGLEN)).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lWchan")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lCpuid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lRtimeSec")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lRtimeUsec")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lCpticks")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lPctcpu")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lPid")),
                        (PrimitiveArrayLayouts.uByteArray(KI_LNAMELEN)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lName")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.lForw)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.lBack)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.lLaddr)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.lAddr)
                    (PrimitiveLayouts.I32).writeNative(addr + 32L, value.lLid)
                    (PrimitiveLayouts.I32).writeNative(addr + 36L, value.lFlag)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.lSwtime)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.lSlptime)
                    (PrimitiveLayouts.I32).writeNative(addr + 48L, value.lSchedflags)
                    (PrimitiveLayouts.I32).writeNative(addr + 52L, value.lHoldcnt)
                    (PrimitiveLayouts.U8).writeNative(addr + 56L, value.lPriority)
                    (PrimitiveLayouts.U8).writeNative(addr + 57L, value.lUsrpri)
                    (PrimitiveLayouts.I8).writeNative(addr + 58L, value.lStat)
                    (PrimitiveLayouts.I8).writeNative(addr + 59L, value.lPad1)
                    (PrimitiveLayouts.I32).writeNative(addr + 60L, value.lPad2)
                    (PrimitiveArrayLayouts.uByteArray(KI_WMESGLEN)).writeNative(addr + 64L, value.lWmesg)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lWchan"), value.lWchan)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lCpuid"), value.lCpuid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lRtimeSec"), value.lRtimeSec)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lRtimeUsec"), value.lRtimeUsec)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lCpticks"), value.lCpticks)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lPctcpu"), value.lPctcpu)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lPid"), value.lPid)
                    (PrimitiveArrayLayouts.uByteArray(KI_LNAMELEN)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lName"), value.lName)
                },
            )

        public fun typeLayout(): StructTypeLayout<KinfoLwp> = TYPE_LAYOUT
    }
}

public open class KinfoVmentry(
    public var kveStart: ULong,
    public var kveEnd: ULong,
    public var kveOffset: ULong,
    public var kveType: UInt,
    public var kveFlags: UInt,
    public var kveCount: UInt,
    public var kveWiredCount: UInt,
    public var kveAdvice: UInt,
    public var kveAttributes: UInt,
    public var kveProtection: UInt,
    public var kveMaxProtection: UInt,
    public var kveRefCount: UInt,
    public var kveInheritance: UInt,
    public var kveVnFileid: ULong,
    public var kveVnSize: ULong,
    public var kveVnFsid: ULong,
    public var kveVnRdev: ULong,
    public var kveVnType: UInt,
    public var kveVnMode: UInt,
    public var kvePath: UByteArray,
) {
    public open fun clone(): KinfoVmentry = KinfoVmentry(kveStart, kveEnd, kveOffset, kveType, kveFlags, kveCount, kveWiredCount, kveAdvice, kveAttributes, kveProtection, kveMaxProtection, kveRefCount, kveInheritance, kveVnFileid, kveVnSize, kveVnFsid, kveVnRdev, kveVnType, kveVnMode, kvePath)

    override fun toString(): String = "KinfoVmentry(kveStart=$kveStart, kveEnd=$kveEnd, kveOffset=$kveOffset, kveType=$kveType, kveFlags=$kveFlags, kveCount=$kveCount, kveWiredCount=$kveWiredCount, kveAdvice=$kveAdvice, kveAttributes=$kveAttributes, kveProtection=$kveProtection, kveMaxProtection=$kveMaxProtection, kveRefCount=$kveRefCount, kveInheritance=$kveInheritance, kveVnFileid=$kveVnFileid, kveVnSize=$kveVnSize, kveVnFsid=$kveVnFsid, kveVnRdev=$kveVnRdev, kveVnType=$kveVnType, kveVnMode=$kveVnMode, kvePath=$kvePath)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<KinfoVmentry> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "KinfoVmentry",
                    fields =
                        listOf(
                            FieldSpec("kveStart", 8L, 8L),
                            FieldSpec("kveEnd", 8L, 8L),
                            FieldSpec("kveOffset", 8L, 8L),
                            FieldSpec("kveType", 4L, 4L),
                            FieldSpec("kveFlags", 4L, 4L),
                            FieldSpec("kveCount", 4L, 4L),
                            FieldSpec("kveWiredCount", 4L, 4L),
                            FieldSpec("kveAdvice", 4L, 4L),
                            FieldSpec("kveAttributes", 4L, 4L),
                            FieldSpec("kveProtection", 4L, 4L),
                            FieldSpec("kveMaxProtection", 4L, 4L),
                            FieldSpec("kveRefCount", 4L, 4L),
                            FieldSpec("kveInheritance", 4L, 4L),
                            FieldSpec("kveVnFileid", 8L, 8L),
                            FieldSpec("kveVnSize", 8L, 8L),
                            FieldSpec("kveVnFsid", 8L, 8L),
                            FieldSpec("kveVnRdev", 8L, 8L),
                            FieldSpec("kveVnType", 4L, 4L),
                            FieldSpec("kveVnMode", 4L, 4L),
                            FieldSpec("kvePath", ((PATH_MAX).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    KinfoVmentry(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 44L),
                        (PrimitiveLayouts.U32).readNative(addr + 48L),
                        (PrimitiveLayouts.U32).readNative(addr + 52L),
                        (PrimitiveLayouts.U32).readNative(addr + 56L),
                        (PrimitiveLayouts.U32).readNative(addr + 60L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.U32).readNative(addr + 96L),
                        (PrimitiveLayouts.U32).readNative(addr + 100L),
                        (PrimitiveArrayLayouts.uByteArray(PATH_MAX)).readNative(addr + 104L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.kveStart)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.kveEnd)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.kveOffset)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.kveType)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.kveFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.kveCount)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.kveWiredCount)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.kveAdvice)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.kveAttributes)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.kveProtection)
                    (PrimitiveLayouts.U32).writeNative(addr + 52L, value.kveMaxProtection)
                    (PrimitiveLayouts.U32).writeNative(addr + 56L, value.kveRefCount)
                    (PrimitiveLayouts.U32).writeNative(addr + 60L, value.kveInheritance)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.kveVnFileid)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.kveVnSize)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.kveVnFsid)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.kveVnRdev)
                    (PrimitiveLayouts.U32).writeNative(addr + 96L, value.kveVnType)
                    (PrimitiveLayouts.U32).writeNative(addr + 100L, value.kveVnMode)
                    (PrimitiveArrayLayouts.uByteArray(PATH_MAX)).writeNative(addr + 104L, value.kvePath)
                },
            )

        public fun typeLayout(): StructTypeLayout<KinfoVmentry> = TYPE_LAYOUT
    }
}

public open class CAnonymousPosixSpawnFaeOpen internal constructor(
    pathCtorArg: MutPtr,
    public var oflag: CInt,
    public var mode: ModeT,
) {
    public var path: MutPtr = pathCtorArg
        internal set

    public open fun clone(): CAnonymousPosixSpawnFaeOpen = CAnonymousPosixSpawnFaeOpen(path, oflag, mode)

    override fun toString(): String = "CAnonymousPosixSpawnFaeOpen(path=$path, oflag=$oflag, mode=$mode)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousPosixSpawnFaeOpen> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousPosixSpawnFaeOpen",
                    fields =
                        listOf(
                            FieldSpec("path", 8L, 8L),
                            FieldSpec("oflag", 4L, 4L),
                            FieldSpec("mode", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousPosixSpawnFaeOpen(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.path)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.oflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.mode)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousPosixSpawnFaeOpen> = TYPE_LAYOUT

        public operator fun invoke(
            path: MutPtr,
            oflag: CInt,
            mode: ModeT,
        ): CAnonymousPosixSpawnFaeOpen =
            CAnonymousPosixSpawnFaeOpen(
                pathCtorArg = path,
                oflag = oflag,
                mode = mode,
            )
    }
}

public open class CAnonymousPosixSpawnFaeDup2(
    public var newfildes: CInt,
) {
    public open fun clone(): CAnonymousPosixSpawnFaeDup2 = CAnonymousPosixSpawnFaeDup2(newfildes)

    override fun toString(): String = "CAnonymousPosixSpawnFaeDup2(newfildes=$newfildes)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousPosixSpawnFaeDup2> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousPosixSpawnFaeDup2",
                    fields =
                        listOf(
                            FieldSpec("newfildes", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousPosixSpawnFaeDup2(
                        (PrimitiveLayouts.I32).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.newfildes)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousPosixSpawnFaeDup2> = TYPE_LAYOUT
    }
}

public open class PosixSpawnattrT(
    public var saFlags: CShort,
    public var saPgroup: PidT,
    public var saSchedparam: SchedParam,
    public var saSchedpolicy: CInt,
    public var saSigdefault: SigsetT,
    public var saSigmask: SigsetT,
) {
    public open fun clone(): PosixSpawnattrT = PosixSpawnattrT(saFlags, saPgroup, saSchedparam, saSchedpolicy, saSigdefault, saSigmask)

    override fun toString(): String = "PosixSpawnattrT(saFlags=$saFlags, saPgroup=$saPgroup, saSchedparam=$saSchedparam, saSchedpolicy=$saSchedpolicy, saSigdefault=$saSigdefault, saSigmask=$saSigmask)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PosixSpawnattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PosixSpawnattrT",
                    fields =
                        listOf(
                            FieldSpec("saFlags", 2L, 2L),
                            FieldSpec("saPgroup", 4L, 4L),
                            FieldSpec("saSchedparam", SchedParam.typeLayout().sizeBytes, SchedParam.typeLayout().alignBytes),
                            FieldSpec("saSchedpolicy", 4L, 4L),
                            FieldSpec("saSigdefault", 16L, 4L),
                            FieldSpec("saSigmask", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PosixSpawnattrT(
                        (PrimitiveLayouts.I16).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (SchedParam.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saSchedparam")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saSchedpolicy")),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saSigdefault")),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saSigmask")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I16).writeNative(addr, value.saFlags)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.saPgroup)
                    (SchedParam.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saSchedparam"), value.saSchedparam)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saSchedpolicy"), value.saSchedpolicy)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saSigdefault"), value.saSigdefault)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saSigmask"), value.saSigmask)
                },
            )

        public fun typeLayout(): StructTypeLayout<PosixSpawnattrT> = TYPE_LAYOUT
    }
}

public open class PosixSpawnFileActionsEntryT(
    public var faeAction: FaeAction,
    public var faeFildes: CInt,
    public var faeData: CAnonymousPosixSpawnFae,
) {
    public open fun clone(): PosixSpawnFileActionsEntryT = PosixSpawnFileActionsEntryT(faeAction, faeFildes, faeData)

    override fun toString(): String = "PosixSpawnFileActionsEntryT(faeAction=$faeAction, faeFildes=$faeFildes, faeData=$faeData)"

    public companion object
}

public open class PosixSpawnFileActionsT internal constructor(
    public var size: CUint,
    public var len: CUint,
    faeCtorArg: MutPtr,
) {
    public var fae: MutPtr = faeCtorArg
        internal set

    public open fun clone(): PosixSpawnFileActionsT = PosixSpawnFileActionsT(size, len, fae)

    override fun toString(): String = "PosixSpawnFileActionsT(size=$size, len=$len, fae=$fae)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PosixSpawnFileActionsT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PosixSpawnFileActionsT",
                    fields =
                        listOf(
                            FieldSpec("size", 4L, 4L),
                            FieldSpec("len", 4L, 4L),
                            FieldSpec("fae", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PosixSpawnFileActionsT(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.size)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.len)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.fae)
                },
            )

        public fun typeLayout(): StructTypeLayout<PosixSpawnFileActionsT> = TYPE_LAYOUT

        public operator fun invoke(
            size: CUint,
            len: CUint,
            fae: MutPtr,
        ): PosixSpawnFileActionsT =
            PosixSpawnFileActionsT(
                size = size,
                len = len,
                faeCtorArg = fae,
            )
    }
}

public open class PtraceLwpinfo(
    public var plLwpid: LwpidT,
    public var plEvent: CInt,
) {
    public open fun clone(): PtraceLwpinfo = PtraceLwpinfo(plLwpid, plEvent)

    override fun toString(): String = "PtraceLwpinfo(plLwpid=$plLwpid, plEvent=$plEvent)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtraceLwpinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtraceLwpinfo",
                    fields =
                        listOf(
                            FieldSpec("plLwpid", 4L, 4L),
                            FieldSpec("plEvent", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtraceLwpinfo(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.plLwpid)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.plEvent)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtraceLwpinfo> = TYPE_LAYOUT
    }
}

public open class PtraceLwpstatus internal constructor(
    public var plLwpid: LwpidT,
    public var plSigpend: SigsetT,
    public var plSigmask: SigsetT,
    public var plName: UByteArray,
    plPrivateCtorArg: MutPtr,
) {
    public var plPrivate: MutPtr = plPrivateCtorArg
        internal set

    public open fun clone(): PtraceLwpstatus = PtraceLwpstatus(plLwpid, plSigpend, plSigmask, plName, plPrivate)

    override fun toString(): String = "PtraceLwpstatus(plLwpid=$plLwpid, plSigpend=$plSigpend, plSigmask=$plSigmask, plName=$plName, plPrivate=$plPrivate)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtraceLwpstatus> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtraceLwpstatus",
                    fields =
                        listOf(
                            FieldSpec("plLwpid", 4L, 4L),
                            FieldSpec("plSigpend", 16L, 4L),
                            FieldSpec("plSigmask", 16L, 4L),
                            FieldSpec("plName", 20L, 1L),
                            FieldSpec("plPrivate", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtraceLwpstatus(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (SigsetT.typeLayout()).readNative(addr + 4L),
                        (SigsetT.typeLayout()).readNative(addr + 20L),
                        (PrimitiveArrayLayouts.uByteArray(20)).readNative(addr + 36L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 56L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.plLwpid)
                    (SigsetT.typeLayout()).writeNative(addr + 4L, value.plSigpend)
                    (SigsetT.typeLayout()).writeNative(addr + 20L, value.plSigmask)
                    (PrimitiveArrayLayouts.uByteArray(20)).writeNative(addr + 36L, value.plName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 56L, value.plPrivate)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtraceLwpstatus> = TYPE_LAYOUT

        public operator fun invoke(
            plLwpid: LwpidT,
            plSigpend: SigsetT,
            plSigmask: SigsetT,
            plName: UByteArray,
            plPrivate: MutPtr,
        ): PtraceLwpstatus =
            PtraceLwpstatus(
                plLwpid = plLwpid,
                plSigpend = plSigpend,
                plSigmask = plSigmask,
                plName = plName,
                plPrivateCtorArg = plPrivate,
            )
    }
}

public open class PtraceSiginfo(
    public var psiSiginfo: SiginfoT,
    public var psiLwpid: LwpidT,
) {
    public open fun clone(): PtraceSiginfo = PtraceSiginfo(psiSiginfo, psiLwpid)

    override fun toString(): String = "PtraceSiginfo(psiSiginfo=$psiSiginfo, psiLwpid=$psiLwpid)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtraceSiginfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtraceSiginfo",
                    fields =
                        listOf(
                            FieldSpec("psiSiginfo", 128L, 8L),
                            FieldSpec("psiLwpid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtraceSiginfo(
                        (SiginfoT.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 128L),
                    )
                },
                { addr, value ->
                    (SiginfoT.typeLayout()).writeNative(addr, value.psiSiginfo)
                    (PrimitiveLayouts.I32).writeNative(addr + 128L, value.psiLwpid)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtraceSiginfo> = TYPE_LAYOUT
    }
}

public open class PtraceEvent(
    public var peSetEvent: CInt,
) {
    public open fun clone(): PtraceEvent = PtraceEvent(peSetEvent)

    override fun toString(): String = "PtraceEvent(peSetEvent=$peSetEvent)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtraceEvent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtraceEvent",
                    fields =
                        listOf(
                            FieldSpec("peSetEvent", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtraceEvent(
                        (PrimitiveLayouts.I32).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.peSetEvent)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtraceEvent> = TYPE_LAYOUT
    }
}

public open class Sysctldesc(
    public var descrNum: Int,
    public var descrVer: UInt,
    public var descrLen: UInt,
    public var descrStr: UByteArray,
) {
    public open fun clone(): Sysctldesc = Sysctldesc(descrNum, descrVer, descrLen, descrStr)

    override fun toString(): String = "Sysctldesc(descrNum=$descrNum, descrVer=$descrVer, descrLen=$descrLen, descrStr=$descrStr)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sysctldesc> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sysctldesc",
                    fields =
                        listOf(
                            FieldSpec("descrNum", 4L, 4L),
                            FieldSpec("descrVer", 4L, 4L),
                            FieldSpec("descrLen", 4L, 4L),
                            FieldSpec("descrStr", 1L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sysctldesc(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uByteArray(1)).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.descrNum)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.descrVer)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.descrLen)
                    (PrimitiveArrayLayouts.uByteArray(1)).writeNative(addr + 12L, value.descrStr)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sysctldesc> = TYPE_LAYOUT
    }
}

public open class TcpInfo(
    public var tcpiState: UByte,
    public var tcpiCaState: UByte,
    public var tcpiRetransmits: UByte,
    public var tcpiProbes: UByte,
    public var tcpiBackoff: UByte,
    public var tcpiOptions: UByte,
    public var tcpSndWscale: UByte,
    public var tcpRcvWscale: UByte,
    public var tcpiRto: UInt,
    public var tcpiAto: UInt,
    public var tcpiSndMss: UInt,
    public var tcpiRcvMss: UInt,
    public var tcpiUnacked: UInt,
    public var tcpiSacked: UInt,
    public var tcpiLost: UInt,
    public var tcpiRetrans: UInt,
    public var tcpiFackets: UInt,
    public var tcpiLastDataSent: UInt,
    public var tcpiLastAckSent: UInt,
    public var tcpiLastDataRecv: UInt,
    public var tcpiLastAckRecv: UInt,
    public var tcpiPmtu: UInt,
    public var tcpiRcvSsthresh: UInt,
    public var tcpiRtt: UInt,
    public var tcpiRttvar: UInt,
    public var tcpiSndSsthresh: UInt,
    public var tcpiSndCwnd: UInt,
    public var tcpiAdvmss: UInt,
    public var tcpiReordering: UInt,
    public var tcpiRcvRtt: UInt,
    public var tcpiRcvSpace: UInt,
    public var tcpiSndWnd: UInt,
    public var tcpiSndBwnd: UInt,
    public var tcpiSndNxt: UInt,
    public var tcpiRcvNxt: UInt,
    public var tcpiToeTid: UInt,
    public var tcpiSndRexmitpack: UInt,
    public var tcpiRcvOoopack: UInt,
    public var tcpiSndZerowin: UInt,
    public var tcpiPad: UIntArray,
) {
    public open fun clone(): TcpInfo = TcpInfo(tcpiState, tcpiCaState, tcpiRetransmits, tcpiProbes, tcpiBackoff, tcpiOptions, tcpSndWscale, tcpRcvWscale, tcpiRto, tcpiAto, tcpiSndMss, tcpiRcvMss, tcpiUnacked, tcpiSacked, tcpiLost, tcpiRetrans, tcpiFackets, tcpiLastDataSent, tcpiLastAckSent, tcpiLastDataRecv, tcpiLastAckRecv, tcpiPmtu, tcpiRcvSsthresh, tcpiRtt, tcpiRttvar, tcpiSndSsthresh, tcpiSndCwnd, tcpiAdvmss, tcpiReordering, tcpiRcvRtt, tcpiRcvSpace, tcpiSndWnd, tcpiSndBwnd, tcpiSndNxt, tcpiRcvNxt, tcpiToeTid, tcpiSndRexmitpack, tcpiRcvOoopack, tcpiSndZerowin, tcpiPad)

    override fun toString(): String = "TcpInfo(tcpiState=$tcpiState, tcpiCaState=$tcpiCaState, tcpiRetransmits=$tcpiRetransmits, tcpiProbes=$tcpiProbes, tcpiBackoff=$tcpiBackoff, tcpiOptions=$tcpiOptions, tcpSndWscale=$tcpSndWscale, tcpRcvWscale=$tcpRcvWscale, tcpiRto=$tcpiRto, tcpiAto=$tcpiAto, tcpiSndMss=$tcpiSndMss, tcpiRcvMss=$tcpiRcvMss, tcpiUnacked=$tcpiUnacked, tcpiSacked=$tcpiSacked, tcpiLost=$tcpiLost, tcpiRetrans=$tcpiRetrans, tcpiFackets=$tcpiFackets, tcpiLastDataSent=$tcpiLastDataSent, tcpiLastAckSent=$tcpiLastAckSent, tcpiLastDataRecv=$tcpiLastDataRecv, tcpiLastAckRecv=$tcpiLastAckRecv, tcpiPmtu=$tcpiPmtu, tcpiRcvSsthresh=$tcpiRcvSsthresh, tcpiRtt=$tcpiRtt, tcpiRttvar=$tcpiRttvar, tcpiSndSsthresh=$tcpiSndSsthresh, tcpiSndCwnd=$tcpiSndCwnd, tcpiAdvmss=$tcpiAdvmss, tcpiReordering=$tcpiReordering, tcpiRcvRtt=$tcpiRcvRtt, tcpiRcvSpace=$tcpiRcvSpace, tcpiSndWnd=$tcpiSndWnd, tcpiSndBwnd=$tcpiSndBwnd, tcpiSndNxt=$tcpiSndNxt, tcpiRcvNxt=$tcpiRcvNxt, tcpiToeTid=$tcpiToeTid, tcpiSndRexmitpack=$tcpiSndRexmitpack, tcpiRcvOoopack=$tcpiRcvOoopack, tcpiSndZerowin=$tcpiSndZerowin, tcpiPad=$tcpiPad)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TcpInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TcpInfo",
                    fields =
                        listOf(
                            FieldSpec("tcpiState", 1L, 1L),
                            FieldSpec("tcpiCaState", 1L, 1L),
                            FieldSpec("tcpiRetransmits", 1L, 1L),
                            FieldSpec("tcpiProbes", 1L, 1L),
                            FieldSpec("tcpiBackoff", 1L, 1L),
                            FieldSpec("tcpiOptions", 1L, 1L),
                            FieldSpec("tcpSndWscale", 1L, 1L),
                            FieldSpec("tcpRcvWscale", 1L, 1L),
                            FieldSpec("tcpiRto", 4L, 4L),
                            FieldSpec("tcpiAto", 4L, 4L),
                            FieldSpec("tcpiSndMss", 4L, 4L),
                            FieldSpec("tcpiRcvMss", 4L, 4L),
                            FieldSpec("tcpiUnacked", 4L, 4L),
                            FieldSpec("tcpiSacked", 4L, 4L),
                            FieldSpec("tcpiLost", 4L, 4L),
                            FieldSpec("tcpiRetrans", 4L, 4L),
                            FieldSpec("tcpiFackets", 4L, 4L),
                            FieldSpec("tcpiLastDataSent", 4L, 4L),
                            FieldSpec("tcpiLastAckSent", 4L, 4L),
                            FieldSpec("tcpiLastDataRecv", 4L, 4L),
                            FieldSpec("tcpiLastAckRecv", 4L, 4L),
                            FieldSpec("tcpiPmtu", 4L, 4L),
                            FieldSpec("tcpiRcvSsthresh", 4L, 4L),
                            FieldSpec("tcpiRtt", 4L, 4L),
                            FieldSpec("tcpiRttvar", 4L, 4L),
                            FieldSpec("tcpiSndSsthresh", 4L, 4L),
                            FieldSpec("tcpiSndCwnd", 4L, 4L),
                            FieldSpec("tcpiAdvmss", 4L, 4L),
                            FieldSpec("tcpiReordering", 4L, 4L),
                            FieldSpec("tcpiRcvRtt", 4L, 4L),
                            FieldSpec("tcpiRcvSpace", 4L, 4L),
                            FieldSpec("tcpiSndWnd", 4L, 4L),
                            FieldSpec("tcpiSndBwnd", 4L, 4L),
                            FieldSpec("tcpiSndNxt", 4L, 4L),
                            FieldSpec("tcpiRcvNxt", 4L, 4L),
                            FieldSpec("tcpiToeTid", 4L, 4L),
                            FieldSpec("tcpiSndRexmitpack", 4L, 4L),
                            FieldSpec("tcpiRcvOoopack", 4L, 4L),
                            FieldSpec("tcpiSndZerowin", 4L, 4L),
                            FieldSpec("tcpiPad", 104L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    TcpInfo(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U8).readNative(addr + 2L),
                        (PrimitiveLayouts.U8).readNative(addr + 3L),
                        (PrimitiveLayouts.U8).readNative(addr + 4L),
                        (PrimitiveLayouts.U8).readNative(addr + 5L),
                        (PrimitiveLayouts.U8).readNative(addr + 6L),
                        (PrimitiveLayouts.U8).readNative(addr + 7L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 44L),
                        (PrimitiveLayouts.U32).readNative(addr + 48L),
                        (PrimitiveLayouts.U32).readNative(addr + 52L),
                        (PrimitiveLayouts.U32).readNative(addr + 56L),
                        (PrimitiveLayouts.U32).readNative(addr + 60L),
                        (PrimitiveLayouts.U32).readNative(addr + 64L),
                        (PrimitiveLayouts.U32).readNative(addr + 68L),
                        (PrimitiveLayouts.U32).readNative(addr + 72L),
                        (PrimitiveLayouts.U32).readNative(addr + 76L),
                        (PrimitiveLayouts.U32).readNative(addr + 80L),
                        (PrimitiveLayouts.U32).readNative(addr + 84L),
                        (PrimitiveLayouts.U32).readNative(addr + 88L),
                        (PrimitiveLayouts.U32).readNative(addr + 92L),
                        (PrimitiveLayouts.U32).readNative(addr + 96L),
                        (PrimitiveLayouts.U32).readNative(addr + 100L),
                        (PrimitiveLayouts.U32).readNative(addr + 104L),
                        (PrimitiveLayouts.U32).readNative(addr + 108L),
                        (PrimitiveLayouts.U32).readNative(addr + 112L),
                        (PrimitiveLayouts.U32).readNative(addr + 116L),
                        (PrimitiveLayouts.U32).readNative(addr + 120L),
                        (PrimitiveLayouts.U32).readNative(addr + 124L),
                        (PrimitiveLayouts.U32).readNative(addr + 128L),
                        (PrimitiveArrayLayouts.uIntArray(26)).readNative(addr + 132L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.tcpiState)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.tcpiCaState)
                    (PrimitiveLayouts.U8).writeNative(addr + 2L, value.tcpiRetransmits)
                    (PrimitiveLayouts.U8).writeNative(addr + 3L, value.tcpiProbes)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.tcpiBackoff)
                    (PrimitiveLayouts.U8).writeNative(addr + 5L, value.tcpiOptions)
                    (PrimitiveLayouts.U8).writeNative(addr + 6L, value.tcpSndWscale)
                    (PrimitiveLayouts.U8).writeNative(addr + 7L, value.tcpRcvWscale)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.tcpiRto)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.tcpiAto)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.tcpiSndMss)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.tcpiRcvMss)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.tcpiUnacked)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.tcpiSacked)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.tcpiLost)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.tcpiRetrans)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.tcpiFackets)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.tcpiLastDataSent)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.tcpiLastAckSent)
                    (PrimitiveLayouts.U32).writeNative(addr + 52L, value.tcpiLastDataRecv)
                    (PrimitiveLayouts.U32).writeNative(addr + 56L, value.tcpiLastAckRecv)
                    (PrimitiveLayouts.U32).writeNative(addr + 60L, value.tcpiPmtu)
                    (PrimitiveLayouts.U32).writeNative(addr + 64L, value.tcpiRcvSsthresh)
                    (PrimitiveLayouts.U32).writeNative(addr + 68L, value.tcpiRtt)
                    (PrimitiveLayouts.U32).writeNative(addr + 72L, value.tcpiRttvar)
                    (PrimitiveLayouts.U32).writeNative(addr + 76L, value.tcpiSndSsthresh)
                    (PrimitiveLayouts.U32).writeNative(addr + 80L, value.tcpiSndCwnd)
                    (PrimitiveLayouts.U32).writeNative(addr + 84L, value.tcpiAdvmss)
                    (PrimitiveLayouts.U32).writeNative(addr + 88L, value.tcpiReordering)
                    (PrimitiveLayouts.U32).writeNative(addr + 92L, value.tcpiRcvRtt)
                    (PrimitiveLayouts.U32).writeNative(addr + 96L, value.tcpiRcvSpace)
                    (PrimitiveLayouts.U32).writeNative(addr + 100L, value.tcpiSndWnd)
                    (PrimitiveLayouts.U32).writeNative(addr + 104L, value.tcpiSndBwnd)
                    (PrimitiveLayouts.U32).writeNative(addr + 108L, value.tcpiSndNxt)
                    (PrimitiveLayouts.U32).writeNative(addr + 112L, value.tcpiRcvNxt)
                    (PrimitiveLayouts.U32).writeNative(addr + 116L, value.tcpiToeTid)
                    (PrimitiveLayouts.U32).writeNative(addr + 120L, value.tcpiSndRexmitpack)
                    (PrimitiveLayouts.U32).writeNative(addr + 124L, value.tcpiRcvOoopack)
                    (PrimitiveLayouts.U32).writeNative(addr + 128L, value.tcpiSndZerowin)
                    (PrimitiveArrayLayouts.uIntArray(26)).writeNative(addr + 132L, value.tcpiPad)
                },
            )

        public fun typeLayout(): StructTypeLayout<TcpInfo> = TYPE_LAYOUT
    }
}

public open class InPktinfo(
    public var ipiAddr: InAddr,
    public var ipiIfindex: CUint,
) {
    public open fun clone(): InPktinfo = InPktinfo(ipiAddr, ipiIfindex)

    override fun toString(): String = "InPktinfo(ipiAddr=$ipiAddr, ipiIfindex=$ipiIfindex)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InPktinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InPktinfo",
                    fields =
                        listOf(
                            FieldSpec("ipiAddr", 4L, 4L),
                            FieldSpec("ipiIfindex", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InPktinfo(
                        (InAddr.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (InAddr.typeLayout()).writeNative(addr, value.ipiAddr)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.ipiIfindex)
                },
            )

        public fun typeLayout(): StructTypeLayout<InPktinfo> = TYPE_LAYOUT
    }
}

public open class Arphdr(
    public var arHrd: UShort,
    public var arPro: UShort,
    public var arHln: UByte,
    public var arPln: UByte,
    public var arOp: UShort,
) {
    public open fun clone(): Arphdr = Arphdr(arHrd, arPro, arHln, arPln, arOp)

    override fun toString(): String = "Arphdr(arHrd=$arHrd, arPro=$arPro, arHln=$arHln, arPln=$arPln, arOp=$arOp)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Arphdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Arphdr",
                    fields =
                        listOf(
                            FieldSpec("arHrd", 2L, 2L),
                            FieldSpec("arPro", 2L, 2L),
                            FieldSpec("arHln", 1L, 1L),
                            FieldSpec("arPln", 1L, 1L),
                            FieldSpec("arOp", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Arphdr(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U8).readNative(addr + 4L),
                        (PrimitiveLayouts.U8).readNative(addr + 5L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.arHrd)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.arPro)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.arHln)
                    (PrimitiveLayouts.U8).writeNative(addr + 5L, value.arPln)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.arOp)
                },
            )

        public fun typeLayout(): StructTypeLayout<Arphdr> = TYPE_LAYOUT
    }
}

public open class InAddr(
    public var sAddr: InAddrT,
) {
    public open fun clone(): InAddr = InAddr(sAddr)

    override fun toString(): String = "InAddr(sAddr=$sAddr)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InAddr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InAddr",
                    fields =
                        listOf(
                            FieldSpec("sAddr", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InAddr(
                        (PrimitiveLayouts.U32).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.sAddr)
                },
            )

        public fun typeLayout(): StructTypeLayout<InAddr> = TYPE_LAYOUT
    }
}

public open class IpMreq(
    public var imrMultiaddr: InAddr,
    public var imrInterface: InAddr,
) {
    public open fun clone(): IpMreq = IpMreq(imrMultiaddr, imrInterface)

    override fun toString(): String = "IpMreq(imrMultiaddr=$imrMultiaddr, imrInterface=$imrInterface)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IpMreq> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IpMreq",
                    fields =
                        listOf(
                            FieldSpec("imrMultiaddr", 4L, 4L),
                            FieldSpec("imrInterface", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IpMreq(
                        (InAddr.typeLayout()).readNative(addr),
                        (InAddr.typeLayout()).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (InAddr.typeLayout()).writeNative(addr, value.imrMultiaddr)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.imrInterface)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpMreq> = TYPE_LAYOUT
    }
}

public open class SockaddrIn(
    public var sinLen: UByte,
    public var sinFamily: SaFamilyT,
    public var sinPort: InPortT,
    public var sinAddr: InAddr,
    public var sinZero: ByteArray,
) {
    public open fun clone(): SockaddrIn = SockaddrIn(sinLen, sinFamily, sinPort, sinAddr, sinZero)

    override fun toString(): String = "SockaddrIn(sinLen=$sinLen, sinFamily=$sinFamily, sinPort=$sinPort, sinAddr=$sinAddr, sinZero=$sinZero)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrIn> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrIn",
                    fields =
                        listOf(
                            FieldSpec("sinLen", 1L, 1L),
                            FieldSpec("sinFamily", 1L, 1L),
                            FieldSpec("sinPort", 2L, 2L),
                            FieldSpec("sinAddr", 4L, 4L),
                            FieldSpec("sinZero", 8L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrIn(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (InAddr.typeLayout()).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.byteArray(8)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.sinLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.sinFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sinPort)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.sinAddr)
                    (PrimitiveArrayLayouts.byteArray(8)).writeNative(addr + 8L, value.sinZero)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrIn> = TYPE_LAYOUT
    }
}

public open class Dirent(
    public var dFileno: InoT,
    public var dReclen: UShort,
    public var dNamlen: UShort,
    public var dType: UByte,
    public var dName: UByteArray,
) {
    public open fun clone(): Dirent = Dirent(dFileno, dReclen, dNamlen, dType, dName)

    override fun toString(): String = "Dirent(dFileno=$dFileno, dReclen=$dReclen, dNamlen=$dNamlen, dType=$dType, dName=$dName)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dirent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dirent",
                    fields =
                        listOf(
                            FieldSpec("dFileno", 8L, 8L),
                            FieldSpec("dReclen", 2L, 2L),
                            FieldSpec("dNamlen", 2L, 2L),
                            FieldSpec("dType", 1L, 1L),
                            FieldSpec("dName", 512L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dirent(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 8L),
                        (PrimitiveLayouts.U16).readNative(addr + 10L),
                        (PrimitiveLayouts.U8).readNative(addr + 12L),
                        (PrimitiveArrayLayouts.uByteArray(512)).readNative(addr + 13L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dFileno)
                    (PrimitiveLayouts.U16).writeNative(addr + 8L, value.dReclen)
                    (PrimitiveLayouts.U16).writeNative(addr + 10L, value.dNamlen)
                    (PrimitiveLayouts.U8).writeNative(addr + 12L, value.dType)
                    (PrimitiveArrayLayouts.uByteArray(512)).writeNative(addr + 13L, value.dName)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent> = TYPE_LAYOUT
    }
}

public open class SockaddrStorage(
    public var ssLen: UByte,
    public var ssFamily: SaFamilyT,
    public var ssPad1: UByteArray,
    public var ssPad2: Long,
    public var ssPad3: UByteArray,
) {
    public open fun clone(): SockaddrStorage = SockaddrStorage(ssLen, ssFamily, ssPad1, ssPad2, ssPad3)

    override fun toString(): String = "SockaddrStorage(ssLen=$ssLen, ssFamily=$ssFamily, ssPad1=$ssPad1, ssPad2=$ssPad2, ssPad3=$ssPad3)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrStorage> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrStorage",
                    fields =
                        listOf(
                            FieldSpec("ssLen", 1L, 1L),
                            FieldSpec("ssFamily", 1L, 1L),
                            FieldSpec("ssPad1", 6L, 1L),
                            FieldSpec("ssPad2", 8L, 8L),
                            FieldSpec("ssPad3", 112L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrStorage(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveArrayLayouts.uByteArray(6)).readNative(addr + 2L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uByteArray(112)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.ssLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.ssFamily)
                    (PrimitiveArrayLayouts.uByteArray(6)).writeNative(addr + 2L, value.ssPad1)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.ssPad2)
                    (PrimitiveArrayLayouts.uByteArray(112)).writeNative(addr + 16L, value.ssPad3)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrStorage> = TYPE_LAYOUT
    }
}

public open class Sigevent internal constructor(
    public var sigevNotify: CInt,
    public var sigevSigno: CInt,
    public var sigevValue: Sigval,
    unused1CtorArg: MutPtr,
    sigevNotifyAttributesCtorArg: MutPtr,
) {
    public var unused1: MutPtr = unused1CtorArg
        internal set

    // actually a function pointer
    public var sigevNotifyAttributes: MutPtr = sigevNotifyAttributesCtorArg
        internal set

    public open fun clone(): Sigevent = Sigevent(sigevNotify, sigevSigno, sigevValue, unused1, sigevNotifyAttributes)

    override fun toString(): String = "Sigevent(sigevNotify=$sigevNotify, sigevSigno=$sigevSigno, sigevValue=$sigevValue, unused1=$unused1, sigevNotifyAttributes=$sigevNotifyAttributes)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sigevent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sigevent",
                    fields =
                        listOf(
                            FieldSpec("sigevNotify", 4L, 4L),
                            FieldSpec("sigevSigno", 4L, 4L),
                            FieldSpec("sigevValue", Sigval.typeLayout().sizeBytes, Sigval.typeLayout().alignBytes),
                            FieldSpec("unused1", 8L, 8L),
                            FieldSpec("sigevNotifyAttributes", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigevent(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (Sigval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevValue")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevNotifyAttributes")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.sigevNotify)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.sigevSigno)
                    (Sigval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevValue"), value.sigevValue)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1"), value.unused1)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevNotifyAttributes"), value.sigevNotifyAttributes)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sigevent> = TYPE_LAYOUT

        public operator fun invoke(
            sigevNotify: CInt,
            sigevSigno: CInt,
            sigevValue: Sigval,
            unused1: MutPtr,
            sigevNotifyAttributes: MutPtr,
        ): Sigevent =
            Sigevent(
                sigevNotify = sigevNotify,
                sigevSigno = sigevSigno,
                sigevValue = sigevValue,
                unused1CtorArg = unused1,
                sigevNotifyAttributesCtorArg = sigevNotifyAttributes,
            )
    }
}

public open class CAnonymousPosixSpawnFae(
    public var open: CAnonymousPosixSpawnFaeOpen? = null,
    public var dup2: CAnonymousPosixSpawnFaeDup2? = null,
) {
    public open fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__c_anonymous_posix_spawn_fae").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public open fun eq(other: CAnonymousPosixSpawnFae): Boolean = this.open == other.open || this.dup2 == other.dup2

    public override fun hashCode(): Int {
        var state = 0
        run {
            state = 31 * state + (this.open!!).hashCode()
            state = 31 * state + (this.dup2!!).hashCode()
        }
        return state
    }

    override fun equals(other: Any?): Boolean =
        when (other) {
            is CAnonymousPosixSpawnFae -> this.eq(other)
            else -> false
        }

    public companion object {
        public fun typeLayout(): TypeLayout<CAnonymousPosixSpawnFae> =
            object : TypeLayout<CAnonymousPosixSpawnFae> {
                override val alignBytes: Long = listOf((CAnonymousPosixSpawnFaeOpen.typeLayout()).alignBytes, (CAnonymousPosixSpawnFaeDup2.typeLayout()).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((CAnonymousPosixSpawnFaeOpen.typeLayout()).sizeBytes, (CAnonymousPosixSpawnFaeDup2.typeLayout()).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousPosixSpawnFae =
                    CAnonymousPosixSpawnFae(open = (CAnonymousPosixSpawnFaeOpen.typeLayout()).readNative(addr), dup2 = (CAnonymousPosixSpawnFaeDup2.typeLayout()).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousPosixSpawnFae) {
                    value.open?.let { (CAnonymousPosixSpawnFaeOpen.typeLayout()).writeNative(addr, it) }
                    value.dup2?.let { (CAnonymousPosixSpawnFaeDup2.typeLayout()).writeNative(addr, it) }
                }
            }
    }
}
