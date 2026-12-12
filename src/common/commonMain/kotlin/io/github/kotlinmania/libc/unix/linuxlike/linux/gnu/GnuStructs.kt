@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.CcT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.Elf32Word
import io.github.kotlinmania.libc.unix.linuxlike.Elf64Word
import io.github.kotlinmania.libc.unix.linuxlike.Elf64Xword
import io.github.kotlinmania.libc.unix.linuxlike.Sigevent
import io.github.kotlinmania.libc.unix.linuxlike.SpeedT
import io.github.kotlinmania.libc.unix.linuxlike.TcflagT
import io.github.kotlinmania.libc.unix.linuxlike.linux.FanotifyEventInfoHeader
import io.github.kotlinmania.libc.unix.linuxlike.linux.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.linux.S16
import io.github.kotlinmania.libc.unix.linuxlike.linux.S32
import io.github.kotlinmania.libc.unix.linuxlike.linux.SocklenT
import io.github.kotlinmania.libc.unix.linuxlike.linux.U16
import io.github.kotlinmania.libc.unix.linuxlike.linux.U32
import io.github.kotlinmania.libc.unix.linuxlike.linux.U8
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.TimeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.NCCS
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.S64
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.U64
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
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result

// Most `* _SUPER_MAGIC` constants are defined at the `linuxLike` level; the
// following are only available on newer Linux versions than the versions
// currently used in CI in some configurations, so we define them here.
public open class Aiocb internal constructor(
    public var aioFildes: CInt,
    public var aioLioOpcode: CInt,
    public var aioReqprio: CInt,
    aioBufCtorArg: MutPtr,
    public var aioNbytes: SizeT,
    public var aioSigevent: Sigevent,
    nextPrioCtorArg: MutPtr,
    public var absPrio: CInt,
    public var policy: CInt,
    public var errorCode: CInt,
    public var returnValue: SsizeT,
    public var aioOffset: OffT,
    public var glibcReserved: UByteArray,
) {
    public var aioBuf: MutPtr = aioBufCtorArg
        internal set

    public var nextPrio: MutPtr = nextPrioCtorArg
        internal set

    public open fun clone(): Aiocb = Aiocb(aioFildes, aioLioOpcode, aioReqprio, aioBuf, aioNbytes, aioSigevent, nextPrio, absPrio, policy, errorCode, returnValue, aioOffset, glibcReserved)

    override fun toString(): String = "Aiocb(aioFildes=$aioFildes, aioLioOpcode=$aioLioOpcode, aioReqprio=$aioReqprio, aioBuf=$aioBuf, aioNbytes=$aioNbytes, aioSigevent=$aioSigevent, nextPrio=$nextPrio, absPrio=$absPrio, policy=$policy, errorCode=$errorCode, returnValue=$returnValue, aioOffset=$aioOffset, glibcReserved=$glibcReserved)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Aiocb> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Aiocb",
                    fields =
                        listOf(
                            FieldSpec("aioFildes", 4L, 4L),
                            FieldSpec("aioLioOpcode", 4L, 4L),
                            FieldSpec("aioReqprio", 4L, 4L),
                            FieldSpec("aioBuf", 8L, 8L),
                            FieldSpec("aioNbytes", 8L, 8L),
                            FieldSpec("aioSigevent", Sigevent.typeLayout().sizeBytes, Sigevent.typeLayout().alignBytes),
                            FieldSpec("nextPrio", 8L, 8L),
                            FieldSpec("absPrio", 4L, 4L),
                            FieldSpec("policy", 4L, 4L),
                            FieldSpec("errorCode", 4L, 4L),
                            FieldSpec("returnValue", 8L, 8L),
                            FieldSpec("aioOffset", 8L, 8L),
                            FieldSpec("glibcReserved", 32L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Aiocb(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (Sigevent.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioSigevent")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("nextPrio")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("absPrio")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("policy")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("errorCode")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("returnValue")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioOffset")),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.aioFildes)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.aioLioOpcode)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.aioReqprio)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.aioBuf)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.aioNbytes)
                    (Sigevent.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioSigevent"), value.aioSigevent)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("nextPrio"), value.nextPrio)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("absPrio"), value.absPrio)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("policy"), value.policy)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("errorCode"), value.errorCode)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("returnValue"), value.returnValue)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioOffset"), value.aioOffset)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved"), value.glibcReserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Aiocb> = TYPE_LAYOUT

        public operator fun invoke(
            aioFildes: CInt,
            aioLioOpcode: CInt,
            aioReqprio: CInt,
            aioBuf: MutPtr,
            aioNbytes: SizeT,
            aioSigevent: Sigevent,
            nextPrio: MutPtr,
            absPrio: CInt,
            policy: CInt,
            errorCode: CInt,
            returnValue: SsizeT,
            aioOffset: OffT,
            glibcReserved: UByteArray,
        ): Aiocb =
            Aiocb(
                aioFildes = aioFildes,
                aioLioOpcode = aioLioOpcode,
                aioReqprio = aioReqprio,
                aioBufCtorArg = aioBuf,
                aioNbytes = aioNbytes,
                aioSigevent = aioSigevent,
                nextPrioCtorArg = nextPrio,
                absPrio = absPrio,
                policy = policy,
                errorCode = errorCode,
                returnValue = returnValue,
                aioOffset = aioOffset,
                glibcReserved = glibcReserved,
            )
    }
}

public open class ExitStatus(
    public var eTermination: CShort,
    public var eExit: CShort,
) {
    public open fun clone(): ExitStatus = ExitStatus(eTermination, eExit)

    override fun toString(): String = "ExitStatus(eTermination=$eTermination, eExit=$eExit)"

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
                        (PrimitiveLayouts.I16).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I16).writeNative(addr, value.eTermination)
                    (PrimitiveLayouts.I16).writeNative(addr + 2L, value.eExit)
                },
            )

        public fun typeLayout(): StructTypeLayout<ExitStatus> = TYPE_LAYOUT
    }
}

public open class Timeval(
    public var tvSec: Int,
    public var tvUsec: Int,
) {
    public open fun clone(): Timeval = Timeval(tvSec, tvUsec)

    override fun toString(): String = "Timeval(tvSec=$tvSec, tvUsec=$tvUsec)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timeval> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timeval",
                    fields =
                        listOf(
                            FieldSpec("tvSec", 4L, 4L),
                            FieldSpec("tvUsec", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timeval(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.tvSec)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.tvUsec)
                },
            )

        public fun typeLayout(): StructTypeLayout<Timeval> = TYPE_LAYOUT
    }
}

public open class Glob64T internal constructor(
    public var glPathc: SizeT,
    glPathvCtorArg: MutPtr,
    public var glOffs: SizeT,
    public var glFlags: CInt,
    unused1CtorArg: MutPtr,
    unused2CtorArg: MutPtr,
    unused3CtorArg: MutPtr,
    unused4CtorArg: MutPtr,
    unused5CtorArg: MutPtr,
) {
    public var glPathv: MutPtr = glPathvCtorArg
        internal set

    public var unused1: MutPtr = unused1CtorArg
        internal set

    public var unused2: MutPtr = unused2CtorArg
        internal set

    public var unused3: MutPtr = unused3CtorArg
        internal set

    public var unused4: MutPtr = unused4CtorArg
        internal set

    public var unused5: MutPtr = unused5CtorArg
        internal set

    public open fun clone(): Glob64T = Glob64T(glPathc, glPathv, glOffs, glFlags, unused1, unused2, unused3, unused4, unused5)

    override fun toString(): String = "Glob64T(glPathc=$glPathc, glPathv=$glPathv, glOffs=$glOffs, glFlags=$glFlags, unused1=$unused1, unused2=$unused2, unused3=$unused3, unused4=$unused4, unused5=$unused5)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Glob64T> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Glob64T",
                    fields =
                        listOf(
                            FieldSpec("glPathc", 8L, 8L),
                            FieldSpec("glPathv", 8L, 8L),
                            FieldSpec("glOffs", 8L, 8L),
                            FieldSpec("glFlags", 4L, 4L),
                            FieldSpec("unused1", 8L, 8L),
                            FieldSpec("unused2", 8L, 8L),
                            FieldSpec("unused3", 8L, 8L),
                            FieldSpec("unused4", 8L, 8L),
                            FieldSpec("unused5", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Glob64T(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 48L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 56L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 64L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.glPathc)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.glPathv)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.glOffs)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.glFlags)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.unused1)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.unused2)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 48L, value.unused3)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 56L, value.unused4)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 64L, value.unused5)
                },
            )

        public fun typeLayout(): StructTypeLayout<Glob64T> = TYPE_LAYOUT

        public operator fun invoke(
            glPathc: SizeT,
            glPathv: MutPtr,
            glOffs: SizeT,
            glFlags: CInt,
            unused1: MutPtr,
            unused2: MutPtr,
            unused3: MutPtr,
            unused4: MutPtr,
            unused5: MutPtr,
        ): Glob64T =
            Glob64T(
                glPathc = glPathc,
                glPathvCtorArg = glPathv,
                glOffs = glOffs,
                glFlags = glFlags,
                unused1CtorArg = unused1,
                unused2CtorArg = unused2,
                unused3CtorArg = unused3,
                unused4CtorArg = unused4,
                unused5CtorArg = unused5,
            )
    }
}

public open class Msghdr internal constructor(
    msgNameCtorArg: MutPtr,
    public var msgNamelen: SocklenT,
    msgIovCtorArg: MutPtr,
    public var msgIovlen: SizeT,
    msgControlCtorArg: MutPtr,
    public var msgControllen: SizeT,
    public var msgFlags: CInt,
) {
    public var msgName: MutPtr = msgNameCtorArg
        internal set

    public var msgIov: MutPtr = msgIovCtorArg
        internal set

    public var msgControl: MutPtr = msgControlCtorArg
        internal set

    public open fun clone(): Msghdr = Msghdr(msgName, msgNamelen, msgIov, msgIovlen, msgControl, msgControllen, msgFlags)

    override fun toString(): String = "Msghdr(msgName=$msgName, msgNamelen=$msgNamelen, msgIov=$msgIov, msgIovlen=$msgIovlen, msgControl=$msgControl, msgControllen=$msgControllen, msgFlags=$msgFlags)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Msghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Msghdr",
                    fields =
                        listOf(
                            FieldSpec("msgName", 8L, 8L),
                            FieldSpec("msgNamelen", 4L, 4L),
                            FieldSpec("msgIov", 8L, 8L),
                            FieldSpec("msgIovlen", 8L, 8L),
                            FieldSpec("msgControl", 8L, 8L),
                            FieldSpec("msgControllen", 8L, 8L),
                            FieldSpec("msgFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Msghdr(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.I32).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.msgName)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.msgNamelen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.msgIov)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.msgIovlen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.msgControl)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.msgControllen)
                    (PrimitiveLayouts.I32).writeNative(addr + 48L, value.msgFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<Msghdr> = TYPE_LAYOUT

        public operator fun invoke(
            msgName: MutPtr,
            msgNamelen: SocklenT,
            msgIov: MutPtr,
            msgIovlen: SizeT,
            msgControl: MutPtr,
            msgControllen: SizeT,
            msgFlags: CInt,
        ): Msghdr =
            Msghdr(
                msgNameCtorArg = msgName,
                msgNamelen = msgNamelen,
                msgIovCtorArg = msgIov,
                msgIovlen = msgIovlen,
                msgControlCtorArg = msgControl,
                msgControllen = msgControllen,
                msgFlags = msgFlags,
            )
    }
}

public open class Cmsghdr(
    public var cmsgLen: SizeT,
    public var cmsgLevel: CInt,
    public var cmsgType: CInt,
) {
    public open fun clone(): Cmsghdr = Cmsghdr(cmsgLen, cmsgLevel, cmsgType)

    override fun toString(): String = "Cmsghdr(cmsgLen=$cmsgLen, cmsgLevel=$cmsgLevel, cmsgType=$cmsgType)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Cmsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Cmsghdr",
                    fields =
                        listOf(
                            FieldSpec("cmsgLen", 8L, 8L),
                            FieldSpec("cmsgLevel", 4L, 4L),
                            FieldSpec("cmsgType", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Cmsghdr(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.cmsgLen)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.cmsgLevel)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.cmsgType)
                },
            )

        public fun typeLayout(): StructTypeLayout<Cmsghdr> = TYPE_LAYOUT
    }
}

public open class Termios(
    public var cIflag: TcflagT,
    public var cOflag: TcflagT,
    public var cCflag: TcflagT,
    public var cLflag: TcflagT,
    public var cLine: CcT,
    public var cCc: UByteArray,
    public var cIspeed: SpeedT,
    public var cOspeed: SpeedT,
) {
    public open fun clone(): Termios = Termios(cIflag, cOflag, cCflag, cLflag, cLine, cCc, cIspeed, cOspeed)

    override fun toString(): String = "Termios(cIflag=$cIflag, cOflag=$cOflag, cCflag=$cCflag, cLflag=$cLflag, cLine=$cLine, cCc=$cCc, cIspeed=$cIspeed, cOspeed=$cOspeed)"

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
                        (PrimitiveLayouts.U8).readNative(addr + 16L),
                        (PrimitiveArrayLayouts.uByteArray(NCCS)).readNative(addr + 17L),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cIflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.cOflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.cCflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.cLflag)
                    (PrimitiveLayouts.U8).writeNative(addr + 16L, value.cLine)
                    (PrimitiveArrayLayouts.uByteArray(NCCS)).writeNative(addr + 17L, value.cCc)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed"), value.cIspeed)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed"), value.cOspeed)
                },
            )

        public fun typeLayout(): StructTypeLayout<Termios> = TYPE_LAYOUT
    }
}

public open class Mallinfo(
    public var arena: CInt,
    public var ordblks: CInt,
    public var smblks: CInt,
    public var hblks: CInt,
    public var hblkhd: CInt,
    public var usmblks: CInt,
    public var fsmblks: CInt,
    public var uordblks: CInt,
    public var fordblks: CInt,
    public var keepcost: CInt,
) {
    public open fun clone(): Mallinfo = Mallinfo(arena, ordblks, smblks, hblks, hblkhd, usmblks, fsmblks, uordblks, fordblks, keepcost)

    override fun toString(): String = "Mallinfo(arena=$arena, ordblks=$ordblks, smblks=$smblks, hblks=$hblks, hblkhd=$hblkhd, usmblks=$usmblks, fsmblks=$fsmblks, uordblks=$uordblks, fordblks=$fordblks, keepcost=$keepcost)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Mallinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Mallinfo",
                    fields =
                        listOf(
                            FieldSpec("arena", 4L, 4L),
                            FieldSpec("ordblks", 4L, 4L),
                            FieldSpec("smblks", 4L, 4L),
                            FieldSpec("hblks", 4L, 4L),
                            FieldSpec("hblkhd", 4L, 4L),
                            FieldSpec("usmblks", 4L, 4L),
                            FieldSpec("fsmblks", 4L, 4L),
                            FieldSpec("uordblks", 4L, 4L),
                            FieldSpec("fordblks", 4L, 4L),
                            FieldSpec("keepcost", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Mallinfo(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + 28L),
                        (PrimitiveLayouts.I32).readNative(addr + 32L),
                        (PrimitiveLayouts.I32).readNative(addr + 36L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.arena)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.ordblks)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.smblks)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.hblks)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.hblkhd)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.usmblks)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.fsmblks)
                    (PrimitiveLayouts.I32).writeNative(addr + 28L, value.uordblks)
                    (PrimitiveLayouts.I32).writeNative(addr + 32L, value.fordblks)
                    (PrimitiveLayouts.I32).writeNative(addr + 36L, value.keepcost)
                },
            )

        public fun typeLayout(): StructTypeLayout<Mallinfo> = TYPE_LAYOUT
    }
}

public open class Mallinfo2(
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
    public open fun clone(): Mallinfo2 = Mallinfo2(arena, ordblks, smblks, hblks, hblkhd, usmblks, fsmblks, uordblks, fordblks, keepcost)

    override fun toString(): String = "Mallinfo2(arena=$arena, ordblks=$ordblks, smblks=$smblks, hblks=$hblks, hblkhd=$hblkhd, usmblks=$usmblks, fsmblks=$fsmblks, uordblks=$uordblks, fordblks=$fordblks, keepcost=$keepcost)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Mallinfo2> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Mallinfo2",
                    fields =
                        listOf(
                            FieldSpec("arena", 8L, 8L),
                            FieldSpec("ordblks", 8L, 8L),
                            FieldSpec("smblks", 8L, 8L),
                            FieldSpec("hblks", 8L, 8L),
                            FieldSpec("hblkhd", 8L, 8L),
                            FieldSpec("usmblks", 8L, 8L),
                            FieldSpec("fsmblks", 8L, 8L),
                            FieldSpec("uordblks", 8L, 8L),
                            FieldSpec("fordblks", 8L, 8L),
                            FieldSpec("keepcost", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Mallinfo2(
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
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.arena)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.ordblks)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.smblks)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.hblks)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.hblkhd)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.usmblks)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.fsmblks)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.uordblks)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.fordblks)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.keepcost)
                },
            )

        public fun typeLayout(): StructTypeLayout<Mallinfo2> = TYPE_LAYOUT
    }
}

public open class Ntptimeval(
    public var time: Timeval,
    public var maxerror: CLong,
    public var esterror: CLong,
    public var tai: CLong,
    public var glibcReserved1: CLong,
    public var glibcReserved2: CLong,
    public var glibcReserved3: CLong,
    public var glibcReserved4: CLong,
) {
    public open fun clone(): Ntptimeval = Ntptimeval(time, maxerror, esterror, tai, glibcReserved1, glibcReserved2, glibcReserved3, glibcReserved4)

    override fun toString(): String = "Ntptimeval(time=$time, maxerror=$maxerror, esterror=$esterror, tai=$tai, glibcReserved1=$glibcReserved1, glibcReserved2=$glibcReserved2, glibcReserved3=$glibcReserved3, glibcReserved4=$glibcReserved4)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Ntptimeval> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Ntptimeval",
                    fields =
                        listOf(
                            FieldSpec("time", 8L, 4L),
                            FieldSpec("maxerror", 8L, 8L),
                            FieldSpec("esterror", 8L, 8L),
                            FieldSpec("tai", 8L, 8L),
                            FieldSpec("glibcReserved1", 8L, 8L),
                            FieldSpec("glibcReserved2", 8L, 8L),
                            FieldSpec("glibcReserved3", 8L, 8L),
                            FieldSpec("glibcReserved4", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Ntptimeval(
                        (Timeval.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                    )
                },
                { addr, value ->
                    (Timeval.typeLayout()).writeNative(addr, value.time)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.maxerror)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.esterror)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.tai)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.glibcReserved1)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.glibcReserved2)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.glibcReserved3)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.glibcReserved4)
                },
            )

        public fun typeLayout(): StructTypeLayout<Ntptimeval> = TYPE_LAYOUT
    }
}

public open class RegexT internal constructor(
    bufferCtorArg: MutPtr,
    public var allocated: SizeT,
    public var used: SizeT,
    public var syntax: CUlong,
    fastmapCtorArg: MutPtr,
    translateCtorArg: MutPtr,
    public var reNsub: SizeT,
    public var bitfield: UByte,
) {
    public var buffer: MutPtr = bufferCtorArg
        internal set

    public var fastmap: MutPtr = fastmapCtorArg
        internal set

    public var translate: MutPtr = translateCtorArg
        internal set

    public open fun clone(): RegexT = RegexT(buffer, allocated, used, syntax, fastmap, translate, reNsub, bitfield)

    override fun toString(): String = "RegexT(buffer=$buffer, allocated=$allocated, used=$used, syntax=$syntax, fastmap=$fastmap, translate=$translate, reNsub=$reNsub, bitfield=$bitfield)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<RegexT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "RegexT",
                    fields =
                        listOf(
                            FieldSpec("buffer", 8L, 8L),
                            FieldSpec("allocated", 8L, 8L),
                            FieldSpec("used", 8L, 8L),
                            FieldSpec("syntax", 8L, 8L),
                            FieldSpec("fastmap", 8L, 8L),
                            FieldSpec("translate", 8L, 8L),
                            FieldSpec("reNsub", 8L, 8L),
                            FieldSpec("bitfield", 1L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    RegexT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U8).readNative(addr + 56L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.buffer)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.allocated)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.used)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.syntax)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.fastmap)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.translate)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.reNsub)
                    (PrimitiveLayouts.U8).writeNative(addr + 56L, value.bitfield)
                },
            )

        public fun typeLayout(): StructTypeLayout<RegexT> = TYPE_LAYOUT

        public operator fun invoke(
            buffer: MutPtr,
            allocated: SizeT,
            used: SizeT,
            syntax: CUlong,
            fastmap: MutPtr,
            translate: MutPtr,
            reNsub: SizeT,
            bitfield: UByte,
        ): RegexT =
            RegexT(
                bufferCtorArg = buffer,
                allocated = allocated,
                used = used,
                syntax = syntax,
                fastmapCtorArg = fastmap,
                translateCtorArg = translate,
                reNsub = reNsub,
                bitfield = bitfield,
            )
    }
}

public open class Elf64Chdr(
    public var chType: Elf64Word,
    public var chReserved: Elf64Word,
    public var chSize: Elf64Xword,
    public var chAddralign: Elf64Xword,
) {
    public open fun clone(): Elf64Chdr = Elf64Chdr(chType, chReserved, chSize, chAddralign)

    override fun toString(): String = "Elf64Chdr(chType=$chType, chReserved=$chReserved, chSize=$chSize, chAddralign=$chAddralign)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf64Chdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf64Chdr",
                    fields =
                        listOf(
                            FieldSpec("chType", 4L, 4L),
                            FieldSpec("chReserved", 4L, 4L),
                            FieldSpec("chSize", 8L, 8L),
                            FieldSpec("chAddralign", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf64Chdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.chType)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.chReserved)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.chSize)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.chAddralign)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf64Chdr> = TYPE_LAYOUT
    }
}

public open class Elf32Chdr(
    public var chType: Elf32Word,
    public var chSize: Elf32Word,
    public var chAddralign: Elf32Word,
) {
    public open fun clone(): Elf32Chdr = Elf32Chdr(chType, chSize, chAddralign)

    override fun toString(): String = "Elf32Chdr(chType=$chType, chSize=$chSize, chAddralign=$chAddralign)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf32Chdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf32Chdr",
                    fields =
                        listOf(
                            FieldSpec("chType", 4L, 4L),
                            FieldSpec("chSize", 4L, 4L),
                            FieldSpec("chAddralign", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf32Chdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.chType)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.chSize)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.chAddralign)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf32Chdr> = TYPE_LAYOUT
    }
}

public open class Seminfo(
    public var semmap: CInt,
    public var semmni: CInt,
    public var semmns: CInt,
    public var semmnu: CInt,
    public var semmsl: CInt,
    public var semopm: CInt,
    public var semume: CInt,
    public var semusz: CInt,
    public var semvmx: CInt,
    public var semaem: CInt,
) {
    public open fun clone(): Seminfo = Seminfo(semmap, semmni, semmns, semmnu, semmsl, semopm, semume, semusz, semvmx, semaem)

    override fun toString(): String = "Seminfo(semmap=$semmap, semmni=$semmni, semmns=$semmns, semmnu=$semmnu, semmsl=$semmsl, semopm=$semopm, semume=$semume, semusz=$semusz, semvmx=$semvmx, semaem=$semaem)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Seminfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Seminfo",
                    fields =
                        listOf(
                            FieldSpec("semmap", 4L, 4L),
                            FieldSpec("semmni", 4L, 4L),
                            FieldSpec("semmns", 4L, 4L),
                            FieldSpec("semmnu", 4L, 4L),
                            FieldSpec("semmsl", 4L, 4L),
                            FieldSpec("semopm", 4L, 4L),
                            FieldSpec("semume", 4L, 4L),
                            FieldSpec("semusz", 4L, 4L),
                            FieldSpec("semvmx", 4L, 4L),
                            FieldSpec("semaem", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Seminfo(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + 28L),
                        (PrimitiveLayouts.I32).readNative(addr + 32L),
                        (PrimitiveLayouts.I32).readNative(addr + 36L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.semmap)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.semmni)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.semmns)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.semmnu)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.semmsl)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.semopm)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.semume)
                    (PrimitiveLayouts.I32).writeNative(addr + 28L, value.semusz)
                    (PrimitiveLayouts.I32).writeNative(addr + 32L, value.semvmx)
                    (PrimitiveLayouts.I32).writeNative(addr + 36L, value.semaem)
                },
            )

        public fun typeLayout(): StructTypeLayout<Seminfo> = TYPE_LAYOUT
    }
}

public open class PtracePeeksiginfoArgs(
    public var off: U64,
    public var flags: U32,
    public var nr: S32,
) {
    public open fun clone(): PtracePeeksiginfoArgs = PtracePeeksiginfoArgs(off, flags, nr)

    override fun toString(): String = "PtracePeeksiginfoArgs(off=$off, flags=$flags, nr=$nr)"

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
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.off)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.flags)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.nr)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtracePeeksiginfoArgs> = TYPE_LAYOUT
    }
}

public open class CAnonymousPtraceSyscallInfoEntry(
    public var nr: U64,
    public var args: ULongArray,
) {
    public open fun clone(): CAnonymousPtraceSyscallInfoEntry = CAnonymousPtraceSyscallInfoEntry(nr, args)

    override fun toString(): String = "CAnonymousPtraceSyscallInfoEntry(nr=$nr, args=$args)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousPtraceSyscallInfoEntry> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousPtraceSyscallInfoEntry",
                    fields =
                        listOf(
                            FieldSpec("nr", 8L, 8L),
                            FieldSpec("args", 48L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousPtraceSyscallInfoEntry(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveArrayLayouts.uLongArray(6)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.nr)
                    (PrimitiveArrayLayouts.uLongArray(6)).writeNative(addr + 8L, value.args)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousPtraceSyscallInfoEntry> = TYPE_LAYOUT
    }
}

public open class CAnonymousPtraceSyscallInfoExit(
    public var sval: S64,
    public var isError: U8,
) {
    public open fun clone(): CAnonymousPtraceSyscallInfoExit = CAnonymousPtraceSyscallInfoExit(sval, isError)

    override fun toString(): String = "CAnonymousPtraceSyscallInfoExit(sval=$sval, isError=$isError)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousPtraceSyscallInfoExit> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousPtraceSyscallInfoExit",
                    fields =
                        listOf(
                            FieldSpec("sval", 8L, 8L),
                            FieldSpec("isError", 1L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousPtraceSyscallInfoExit(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.sval)
                    (PrimitiveLayouts.U8).writeNative(addr + 8L, value.isError)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousPtraceSyscallInfoExit> = TYPE_LAYOUT
    }
}

public open class CAnonymousPtraceSyscallInfoSeccomp(
    public var nr: U64,
    public var args: ULongArray,
    public var retData: U32,
) {
    public open fun clone(): CAnonymousPtraceSyscallInfoSeccomp = CAnonymousPtraceSyscallInfoSeccomp(nr, args, retData)

    override fun toString(): String = "CAnonymousPtraceSyscallInfoSeccomp(nr=$nr, args=$args, retData=$retData)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousPtraceSyscallInfoSeccomp> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousPtraceSyscallInfoSeccomp",
                    fields =
                        listOf(
                            FieldSpec("nr", 8L, 8L),
                            FieldSpec("args", 48L, 8L),
                            FieldSpec("retData", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousPtraceSyscallInfoSeccomp(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveArrayLayouts.uLongArray(6)).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 56L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.nr)
                    (PrimitiveArrayLayouts.uLongArray(6)).writeNative(addr + 8L, value.args)
                    (PrimitiveLayouts.U32).writeNative(addr + 56L, value.retData)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousPtraceSyscallInfoSeccomp> = TYPE_LAYOUT
    }
}

public open class PtraceSyscallInfo(
    public var op: U8,
    public var pad: UByteArray,
    public var arch: U32,
    public var instructionPointer: U64,
    public var stackPointer: U64,
    public var u: CAnonymousPtraceSyscallInfoData,
) {
    public open fun clone(): PtraceSyscallInfo = PtraceSyscallInfo(op, pad, arch, instructionPointer, stackPointer, u)

    override fun toString(): String = "PtraceSyscallInfo(op=$op, pad=$pad, arch=$arch, instructionPointer=$instructionPointer, stackPointer=$stackPointer, u=$u)"

    public companion object
}

public open class PtraceSudConfig(
    public var mode: U64,
    public var selector: U64,
    public var offset: U64,
    public var len: U64,
) {
    public open fun clone(): PtraceSudConfig = PtraceSudConfig(mode, selector, offset, len)

    override fun toString(): String = "PtraceSudConfig(mode=$mode, selector=$selector, offset=$offset, len=$len)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtraceSudConfig> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtraceSudConfig",
                    fields =
                        listOf(
                            FieldSpec("mode", 8L, 8L),
                            FieldSpec("selector", 8L, 8L),
                            FieldSpec("offset", 8L, 8L),
                            FieldSpec("len", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtraceSudConfig(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.mode)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.selector)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.offset)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.len)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtraceSudConfig> = TYPE_LAYOUT
    }
}

public open class Iocb(
    public var aioData: U64,
    public var aioKey: U32,
    public var aioRwFlags: KernelRwfT,
    public var aioLioOpcode: U16,
    public var aioReqprio: S16,
    public var aioFildes: U32,
    public var aioBuf: U64,
    public var aioNbytes: U64,
    public var aioOffset: S64,
    public var aioReserved2: U64,
    public var aioFlags: U32,
    public var aioResfd: U32,
) {
    public open fun clone(): Iocb = Iocb(aioData, aioKey, aioRwFlags, aioLioOpcode, aioReqprio, aioFildes, aioBuf, aioNbytes, aioOffset, aioReserved2, aioFlags, aioResfd)

    override fun toString(): String = "Iocb(aioData=$aioData, aioKey=$aioKey, aioRwFlags=$aioRwFlags, aioLioOpcode=$aioLioOpcode, aioReqprio=$aioReqprio, aioFildes=$aioFildes, aioBuf=$aioBuf, aioNbytes=$aioNbytes, aioOffset=$aioOffset, aioReserved2=$aioReserved2, aioFlags=$aioFlags, aioResfd=$aioResfd)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Iocb> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Iocb",
                    fields =
                        listOf(
                            FieldSpec("aioData", 8L, 8L),
                            FieldSpec("aioKey", 4L, 4L),
                            FieldSpec("aioRwFlags", 4L, 4L),
                            FieldSpec("aioLioOpcode", 2L, 2L),
                            FieldSpec("aioReqprio", 2L, 2L),
                            FieldSpec("aioFildes", 4L, 4L),
                            FieldSpec("aioBuf", 8L, 8L),
                            FieldSpec("aioNbytes", 8L, 8L),
                            FieldSpec("aioOffset", 8L, 8L),
                            FieldSpec("aioReserved2", 8L, 8L),
                            FieldSpec("aioFlags", 4L, 4L),
                            FieldSpec("aioResfd", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Iocb(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.U16).readNative(addr + 16L),
                        (PrimitiveLayouts.I16).readNative(addr + 18L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U32).readNative(addr + 56L),
                        (PrimitiveLayouts.U32).readNative(addr + 60L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.aioData)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.aioKey)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.aioRwFlags)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.aioLioOpcode)
                    (PrimitiveLayouts.I16).writeNative(addr + 18L, value.aioReqprio)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.aioFildes)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.aioBuf)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.aioNbytes)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.aioOffset)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.aioReserved2)
                    (PrimitiveLayouts.U32).writeNative(addr + 56L, value.aioFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 60L, value.aioResfd)
                },
            )

        public fun typeLayout(): StructTypeLayout<Iocb> = TYPE_LAYOUT
    }
}

// netinet/tcp.h
public open class TcpInfo(
    public var tcpiState: UByte,
    public var tcpiCaState: UByte,
    public var tcpiRetransmits: UByte,
    public var tcpiProbes: UByte,
    public var tcpiBackoff: UByte,
    public var tcpiOptions: UByte,
    /**
     * This contains the bitfields `tcpiSndWscale` and `tcpiRcvWscale`.
     * Each is 4 bits.
     */
    public var tcpiSndRcvWscale: UByte,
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
    public var tcpiTotalRetrans: UInt,
) {
    public open fun clone(): TcpInfo = TcpInfo(tcpiState, tcpiCaState, tcpiRetransmits, tcpiProbes, tcpiBackoff, tcpiOptions, tcpiSndRcvWscale, tcpiRto, tcpiAto, tcpiSndMss, tcpiRcvMss, tcpiUnacked, tcpiSacked, tcpiLost, tcpiRetrans, tcpiFackets, tcpiLastDataSent, tcpiLastAckSent, tcpiLastDataRecv, tcpiLastAckRecv, tcpiPmtu, tcpiRcvSsthresh, tcpiRtt, tcpiRttvar, tcpiSndSsthresh, tcpiSndCwnd, tcpiAdvmss, tcpiReordering, tcpiRcvRtt, tcpiRcvSpace, tcpiTotalRetrans)

    override fun toString(): String = "TcpInfo(tcpiState=$tcpiState, tcpiCaState=$tcpiCaState, tcpiRetransmits=$tcpiRetransmits, tcpiProbes=$tcpiProbes, tcpiBackoff=$tcpiBackoff, tcpiOptions=$tcpiOptions, tcpiSndRcvWscale=$tcpiSndRcvWscale, tcpiRto=$tcpiRto, tcpiAto=$tcpiAto, tcpiSndMss=$tcpiSndMss, tcpiRcvMss=$tcpiRcvMss, tcpiUnacked=$tcpiUnacked, tcpiSacked=$tcpiSacked, tcpiLost=$tcpiLost, tcpiRetrans=$tcpiRetrans, tcpiFackets=$tcpiFackets, tcpiLastDataSent=$tcpiLastDataSent, tcpiLastAckSent=$tcpiLastAckSent, tcpiLastDataRecv=$tcpiLastDataRecv, tcpiLastAckRecv=$tcpiLastAckRecv, tcpiPmtu=$tcpiPmtu, tcpiRcvSsthresh=$tcpiRcvSsthresh, tcpiRtt=$tcpiRtt, tcpiRttvar=$tcpiRttvar, tcpiSndSsthresh=$tcpiSndSsthresh, tcpiSndCwnd=$tcpiSndCwnd, tcpiAdvmss=$tcpiAdvmss, tcpiReordering=$tcpiReordering, tcpiRcvRtt=$tcpiRcvRtt, tcpiRcvSpace=$tcpiRcvSpace, tcpiTotalRetrans=$tcpiTotalRetrans)"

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
                            FieldSpec("tcpiSndRcvWscale", 1L, 1L),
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
                            FieldSpec("tcpiTotalRetrans", 4L, 4L),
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
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.tcpiState)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.tcpiCaState)
                    (PrimitiveLayouts.U8).writeNative(addr + 2L, value.tcpiRetransmits)
                    (PrimitiveLayouts.U8).writeNative(addr + 3L, value.tcpiProbes)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.tcpiBackoff)
                    (PrimitiveLayouts.U8).writeNative(addr + 5L, value.tcpiOptions)
                    (PrimitiveLayouts.U8).writeNative(addr + 6L, value.tcpiSndRcvWscale)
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
                    (PrimitiveLayouts.U32).writeNative(addr + 100L, value.tcpiTotalRetrans)
                },
            )

        public fun typeLayout(): StructTypeLayout<TcpInfo> = TYPE_LAYOUT
    }
}

public open class FanotifyEventInfoPidfd(
    public var hdr: FanotifyEventInfoHeader,
    public var pidfd: S32,
) {
    public open fun clone(): FanotifyEventInfoPidfd = FanotifyEventInfoPidfd(hdr, pidfd)

    override fun toString(): String = "FanotifyEventInfoPidfd(hdr=$hdr, pidfd=$pidfd)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FanotifyEventInfoPidfd> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FanotifyEventInfoPidfd",
                    fields =
                        listOf(
                            FieldSpec("hdr", FanotifyEventInfoHeader.typeLayout().sizeBytes, FanotifyEventInfoHeader.typeLayout().alignBytes),
                            FieldSpec("pidfd", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FanotifyEventInfoPidfd(
                        (FanotifyEventInfoHeader.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("hdr")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pidfd")),
                    )
                },
                { addr, value ->
                    (FanotifyEventInfoHeader.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("hdr"), value.hdr)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pidfd"), value.pidfd)
                },
            )

        public fun typeLayout(): StructTypeLayout<FanotifyEventInfoPidfd> = TYPE_LAYOUT
    }
}

public open class FanotifyEventInfoError(
    public var hdr: FanotifyEventInfoHeader,
    public var error: S32,
    public var errorCount: U32,
) {
    public open fun clone(): FanotifyEventInfoError = FanotifyEventInfoError(hdr, error, errorCount)

    override fun toString(): String = "FanotifyEventInfoError(hdr=$hdr, error=$error, errorCount=$errorCount)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FanotifyEventInfoError> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FanotifyEventInfoError",
                    fields =
                        listOf(
                            FieldSpec("hdr", FanotifyEventInfoHeader.typeLayout().sizeBytes, FanotifyEventInfoHeader.typeLayout().alignBytes),
                            FieldSpec("error", 4L, 4L),
                            FieldSpec("errorCount", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FanotifyEventInfoError(
                        (FanotifyEventInfoHeader.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("hdr")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("error")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("errorCount")),
                    )
                },
                { addr, value ->
                    (FanotifyEventInfoHeader.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("hdr"), value.hdr)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("error"), value.error)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("errorCount"), value.errorCount)
                },
            )

        public fun typeLayout(): StructTypeLayout<FanotifyEventInfoError> = TYPE_LAYOUT
    }
}

public open class SemT(
    public var size: UByteArray,
) {
    public open fun clone(): SemT = SemT(size)

    override fun toString(): String = "SemT(size=$size)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SemT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SemT",
                    fields =
                        listOf(
                            FieldSpec("size", 32L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SemT(
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<SemT> = TYPE_LAYOUT
    }
}

public open class MbstateT(
    public var count: CInt,
    public var wchb: UByteArray,
) {
    public open fun clone(): MbstateT = MbstateT(count, wchb)

    override fun toString(): String = "MbstateT(count=$count, wchb=$wchb)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MbstateT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MbstateT",
                    fields =
                        listOf(
                            FieldSpec("count", 4L, 4L),
                            FieldSpec("wchb", 4L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MbstateT(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(4)).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.count)
                    (PrimitiveArrayLayouts.uByteArray(4)).writeNative(addr + 4L, value.wchb)
                },
            )

        public fun typeLayout(): StructTypeLayout<MbstateT> = TYPE_LAYOUT
    }
}

public open class Fpos64T(
    public var pos: Off64T,
    public var state: MbstateT,
) {
    public open fun clone(): Fpos64T = Fpos64T(pos, state)

    override fun toString(): String = "Fpos64T(pos=$pos, state=$state)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Fpos64T> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Fpos64T",
                    fields =
                        listOf(
                            FieldSpec("pos", 8L, 8L),
                            FieldSpec("state", 8L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Fpos64T(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (MbstateT.typeLayout()).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.pos)
                    (MbstateT.typeLayout()).writeNative(addr + 8L, value.state)
                },
            )

        public fun typeLayout(): StructTypeLayout<Fpos64T> = TYPE_LAYOUT
    }
}

public open class FposT(
    public var pos: OffT,
    public var state: MbstateT,
) {
    public open fun clone(): FposT = FposT(pos, state)

    override fun toString(): String = "FposT(pos=$pos, state=$state)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FposT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FposT",
                    fields =
                        listOf(
                            FieldSpec("pos", 8L, 8L),
                            FieldSpec("state", 8L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FposT(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (MbstateT.typeLayout()).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.pos)
                    (MbstateT.typeLayout()).writeNative(addr + 8L, value.state)
                },
            )

        public fun typeLayout(): StructTypeLayout<FposT> = TYPE_LAYOUT
    }
}

// linux x32 compatibility
// See https://sourceware.org/bugzilla/showBug.cgi?id=16437
public open class Timespec(
    public var tvSec: TimeT,
    public var tvNsec: CLong,
    public var pad: Int,
) {
    public open fun clone(): Timespec = Timespec(tvSec, tvNsec, pad)

    override fun toString(): String = "Timespec(tvSec=$tvSec, tvNsec=$tvNsec, pad=$pad)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timespec> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timespec",
                    fields =
                        listOf(
                            FieldSpec("tvSec", 8L, 8L),
                            FieldSpec("tvNsec", 8L, 8L),
                            FieldSpec("pad", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timespec(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.tvSec)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.tvNsec)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<Timespec> = TYPE_LAYOUT
    }
}

public open class Utmpx(
    public var utType: CShort,
    public var utPid: PidT,
    public var utLine: UByteArray,
    public var utId: UByteArray,
    public var utUser: UByteArray,
    public var utHost: UByteArray,
    public var utExit: ExitStatus,
    public var utSession: CLong,
    public var utTv: Timeval,
    public var utAddrV6: IntArray,
    public var glibcReserved: UByteArray,
) {
    public open fun clone(): Utmpx = Utmpx(utType, utPid, utLine, utId, utUser, utHost, utExit, utSession, utTv, utAddrV6, glibcReserved)

    override fun toString(): String = "Utmpx(utType=$utType, utPid=$utPid, utLine=$utLine, utId=$utId, utUser=$utUser, utHost=$utHost, utExit=$utExit, utSession=$utSession, utTv=$utTv, utAddrV6=$utAddrV6, glibcReserved=$glibcReserved)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utmpx> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utmpx",
                    fields =
                        listOf(
                            FieldSpec("utType", 2L, 2L),
                            FieldSpec("utPid", 4L, 4L),
                            FieldSpec("utLine", ((UT_LINESIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("utId", 4L, 1L),
                            FieldSpec("utUser", ((UT_NAMESIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("utHost", ((UT_HOSTSIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("utExit", 4L, 2L),
                            FieldSpec("utSession", 8L, 8L),
                            FieldSpec("utTv", 8L, 4L),
                            FieldSpec("utAddrV6", 16L, 4L),
                            FieldSpec("glibcReserved", 20L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utmpx(
                        (PrimitiveLayouts.I16).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uByteArray(UT_LINESIZE)).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uByteArray(4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utId")),
                        (PrimitiveArrayLayouts.uByteArray(UT_NAMESIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utUser")),
                        (PrimitiveArrayLayouts.uByteArray(UT_HOSTSIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost")),
                        (ExitStatus.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utExit")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSession")),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv")),
                        (PrimitiveArrayLayouts.intArray(4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utAddrV6")),
                        (PrimitiveArrayLayouts.uByteArray(20)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I16).writeNative(addr, value.utType)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.utPid)
                    (PrimitiveArrayLayouts.uByteArray(UT_LINESIZE)).writeNative(addr + 8L, value.utLine)
                    (PrimitiveArrayLayouts.uByteArray(4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utId"), value.utId)
                    (PrimitiveArrayLayouts.uByteArray(UT_NAMESIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utUser"), value.utUser)
                    (PrimitiveArrayLayouts.uByteArray(UT_HOSTSIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost"), value.utHost)
                    (ExitStatus.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utExit"), value.utExit)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSession"), value.utSession)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv"), value.utTv)
                    (PrimitiveArrayLayouts.intArray(4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utAddrV6"), value.utAddrV6)
                    (PrimitiveArrayLayouts.uByteArray(20)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved"), value.glibcReserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utmpx> = TYPE_LAYOUT
    }
}

public open class SifieldsSigchld(
    public var siPid: PidT,
    public var siUid: UidT,
    public var siStatus: CInt,
    public var siUtime: CLong,
    public var siStime: CLong,
) {
    public open fun clone(): SifieldsSigchld = SifieldsSigchld(siPid, siUid, siStatus, siUtime, siStime)

    override fun toString(): String = "SifieldsSigchld(siPid=$siPid, siUid=$siUid, siStatus=$siStatus, siUtime=$siUtime, siStime=$siStime)"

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
                            FieldSpec("siUtime", 8L, 8L),
                            FieldSpec("siStime", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SifieldsSigchld(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.siPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.siUid)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.siStatus)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.siUtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.siStime)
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
    public var siginfoBase: IntArray,
    public var sifields: Sifields,
) {
    public open fun clone(): SiginfoF = SiginfoF(siginfoBase, sifields)

    override fun toString(): String = "SiginfoF(siginfoBase=$siginfoBase, sifields=$sifields)"

    public companion object
}

public open class CAnonymousPtraceSyscallInfoData(
    public var entry: CAnonymousPtraceSyscallInfoEntry? = null,
    public var exit: CAnonymousPtraceSyscallInfoExit? = null,
    public var seccomp: CAnonymousPtraceSyscallInfoSeccomp? = null,
) {
    public open fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__c_anonymous_ptrace_syscall_info_data").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public open fun eq(other: CAnonymousPtraceSyscallInfoData): Boolean = this.entry == other.entry || this.exit == other.exit || this.seccomp == other.seccomp

    public override fun hashCode(): Int {
        var state = 0
        run {
            state = 31 * state + (this.entry!!).hashCode()
            state = 31 * state + (this.exit!!).hashCode()
            state = 31 * state + (this.seccomp!!).hashCode()
        }
        return state
    }

    override fun equals(other: Any?): Boolean =
        when (other) {
            is CAnonymousPtraceSyscallInfoData -> this.eq(other)
            else -> false
        }

    public companion object {
        public fun typeLayout(): TypeLayout<CAnonymousPtraceSyscallInfoData> =
            object : TypeLayout<CAnonymousPtraceSyscallInfoData> {
                override val alignBytes: Long = listOf((CAnonymousPtraceSyscallInfoEntry.typeLayout()).alignBytes, (CAnonymousPtraceSyscallInfoExit.typeLayout()).alignBytes, (CAnonymousPtraceSyscallInfoSeccomp.typeLayout()).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((CAnonymousPtraceSyscallInfoEntry.typeLayout()).sizeBytes, (CAnonymousPtraceSyscallInfoExit.typeLayout()).sizeBytes, (CAnonymousPtraceSyscallInfoSeccomp.typeLayout()).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousPtraceSyscallInfoData =
                    CAnonymousPtraceSyscallInfoData(entry = (CAnonymousPtraceSyscallInfoEntry.typeLayout()).readNative(addr), exit = (CAnonymousPtraceSyscallInfoExit.typeLayout()).readNative(addr), seccomp = (CAnonymousPtraceSyscallInfoSeccomp.typeLayout()).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousPtraceSyscallInfoData) {
                    value.entry?.let { (CAnonymousPtraceSyscallInfoEntry.typeLayout()).writeNative(addr, it) }
                    value.exit?.let { (CAnonymousPtraceSyscallInfoExit.typeLayout()).writeNative(addr, it) }
                    value.seccomp?.let { (CAnonymousPtraceSyscallInfoSeccomp.typeLayout()).writeNative(addr, it) }
                }
            }
    }
}
