@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.cygwin

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.In6Addr
import io.github.kotlinmania.libc.unix.InAddrT
import io.github.kotlinmania.libc.unix.InPortT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SighandlerT
import io.github.kotlinmania.libc.unix.Sigval
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.Timespec
import io.github.kotlinmania.libc.unix.Timeval
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.fmt.DebugStruct
import io.github.kotlinmania.rustlang.core.fmt.Error
import io.github.kotlinmania.rustlang.core.mem.AlignedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.NativeHandleTypeLayout
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result

public fun interface FnCallback {
    public operator fun invoke(value: Sigval)
}

public open class Itimerspec(
    public var itInterval: Timespec,
    public var itValue: Timespec,
) {
    public open fun clone(): Itimerspec = Itimerspec(itInterval, itValue)

    override fun toString(): String = "Itimerspec(itInterval=$itInterval, itValue=$itValue)"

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

public open class CpuSetT(
    public var bits: ULongArray,
) {
    public open fun clone(): CpuSetT = CpuSetT(bits)

    override fun toString(): String = "CpuSetT(bits=$bits)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CpuSetT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CpuSetT",
                    fields =
                        listOf(
                            FieldSpec("bits", 128L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CpuSetT(
                        (PrimitiveArrayLayouts.uLongArray(16)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(16)).writeNative(addr, value.bits)
                },
            )

        public fun typeLayout(): StructTypeLayout<CpuSetT> = TYPE_LAYOUT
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
                            FieldSpec("saMask", 8L, 8L),
                            FieldSpec("saFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigaction(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.saSigaction)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.saMask)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.saFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sigaction> = TYPE_LAYOUT
    }
}

public open class StackT internal constructor(
    ssSpCtorArg: MutPtr,
    public var ssFlags: CInt,
    public var ssSize: SizeT,
) {
    public var ssSp: MutPtr = ssSpCtorArg
        internal set

    public open fun clone(): StackT = StackT(ssSp, ssFlags, ssSize)

    override fun toString(): String = "StackT(ssSp=$ssSp, ssFlags=$ssFlags, ssSize=$ssSize)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<StackT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "StackT",
                    fields =
                        listOf(
                            FieldSpec("ssSp", 8L, 8L),
                            FieldSpec("ssFlags", 4L, 4L),
                            FieldSpec("ssSize", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    StackT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.ssSp)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.ssFlags)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.ssSize)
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
    tmZoneCtorArg: ConstPtr,
) {
    public var tmZone: ConstPtr = tmZoneCtorArg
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
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 48L),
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
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 48L, value.tmZone)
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
            tmZone: ConstPtr,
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

public open class Bintime(
    public var sec: TimeT,
    public var frac: kotlin.ULong,
) {
    public open fun clone(): Bintime = Bintime(sec, frac)

    override fun toString(): String = "Bintime(sec=$sec, frac=$frac)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Bintime> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Bintime",
                    fields =
                        listOf(
                            FieldSpec("sec", 8L, 8L),
                            FieldSpec("frac", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Bintime(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.sec)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.frac)
                },
            )

        public fun typeLayout(): StructTypeLayout<Bintime> = TYPE_LAYOUT
    }
}

public open class Passwd internal constructor(
    pwNameCtorArg: MutPtr,
    pwPasswdCtorArg: MutPtr,
    public var pwUid: UidT,
    public var pwGid: GidT,
    pwCommentCtorArg: MutPtr,
    pwGecosCtorArg: MutPtr,
    pwDirCtorArg: MutPtr,
    pwShellCtorArg: MutPtr,
) {
    public var pwName: MutPtr = pwNameCtorArg
        internal set

    public var pwPasswd: MutPtr = pwPasswdCtorArg
        internal set

    public var pwComment: MutPtr = pwCommentCtorArg
        internal set

    public var pwGecos: MutPtr = pwGecosCtorArg
        internal set

    public var pwDir: MutPtr = pwDirCtorArg
        internal set

    public var pwShell: MutPtr = pwShellCtorArg
        internal set

    public open fun clone(): Passwd = Passwd(pwName, pwPasswd, pwUid, pwGid, pwComment, pwGecos, pwDir, pwShell)

    override fun toString(): String = "Passwd(pwName=$pwName, pwPasswd=$pwPasswd, pwUid=$pwUid, pwGid=$pwGid, pwComment=$pwComment, pwGecos=$pwGecos, pwDir=$pwDir, pwShell=$pwShell)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Passwd> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Passwd",
                    fields =
                        listOf(
                            FieldSpec("pwName", 8L, 8L),
                            FieldSpec("pwPasswd", 8L, 8L),
                            FieldSpec("pwUid", 4L, 4L),
                            FieldSpec("pwGid", 4L, 4L),
                            FieldSpec("pwComment", 8L, 8L),
                            FieldSpec("pwGecos", 8L, 8L),
                            FieldSpec("pwDir", 8L, 8L),
                            FieldSpec("pwShell", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Passwd(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.pwName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.pwPasswd)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.pwUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.pwGid)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.pwComment)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.pwGecos)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.pwDir)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 48L, value.pwShell)
                },
            )

        public fun typeLayout(): StructTypeLayout<Passwd> = TYPE_LAYOUT

        public operator fun invoke(
            pwName: MutPtr,
            pwPasswd: MutPtr,
            pwUid: UidT,
            pwGid: GidT,
            pwComment: MutPtr,
            pwGecos: MutPtr,
            pwDir: MutPtr,
            pwShell: MutPtr,
        ): Passwd =
            Passwd(
                pwNameCtorArg = pwName,
                pwPasswdCtorArg = pwPasswd,
                pwUid = pwUid,
                pwGid = pwGid,
                pwCommentCtorArg = pwComment,
                pwGecosCtorArg = pwGecos,
                pwDirCtorArg = pwDir,
                pwShellCtorArg = pwShell,
            )
    }
}

public open class IfNameindex internal constructor(
    public var ifIndex: CUint,
    ifNameCtorArg: MutPtr,
) {
    public var ifName: MutPtr = ifNameCtorArg
        internal set

    public open fun clone(): IfNameindex = IfNameindex(ifIndex, ifName)

    override fun toString(): String = "IfNameindex(ifIndex=$ifIndex, ifName=$ifName)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfNameindex> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfNameindex",
                    fields =
                        listOf(
                            FieldSpec("ifIndex", 4L, 4L),
                            FieldSpec("ifName", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IfNameindex(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.ifIndex)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.ifName)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfNameindex> = TYPE_LAYOUT

        public operator fun invoke(
            ifIndex: CUint,
            ifName: MutPtr,
        ): IfNameindex =
            IfNameindex(
                ifIndex = ifIndex,
                ifNameCtorArg = ifName,
            )
    }
}

public open class Ucred(
    public var pid: PidT,
    public var uid: UidT,
    public var gid: GidT,
) {
    public open fun clone(): Ucred = Ucred(pid, uid, gid)

    override fun toString(): String = "Ucred(pid=$pid, uid=$uid, gid=$gid)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Ucred> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Ucred",
                    fields =
                        listOf(
                            FieldSpec("pid", 4L, 4L),
                            FieldSpec("uid", 4L, 4L),
                            FieldSpec("gid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Ucred(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.pid)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.uid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.gid)
                },
            )

        public fun typeLayout(): StructTypeLayout<Ucred> = TYPE_LAYOUT
    }
}

public open class Msghdr internal constructor(
    msgNameCtorArg: MutPtr,
    public var msgNamelen: SocklenT,
    msgIovCtorArg: MutPtr,
    public var msgIovlen: CInt,
    msgControlCtorArg: MutPtr,
    public var msgControllen: SocklenT,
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
                            FieldSpec("msgIovlen", 4L, 4L),
                            FieldSpec("msgControl", 8L, 8L),
                            FieldSpec("msgControllen", 4L, 4L),
                            FieldSpec("msgFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Msghdr(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.I32).readNative(addr + 40L),
                        (PrimitiveLayouts.I32).readNative(addr + 44L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.msgName)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.msgNamelen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.msgIov)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.msgIovlen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.msgControl)
                    (PrimitiveLayouts.I32).writeNative(addr + 40L, value.msgControllen)
                    (PrimitiveLayouts.I32).writeNative(addr + 44L, value.msgFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<Msghdr> = TYPE_LAYOUT

        public operator fun invoke(
            msgName: MutPtr,
            msgNamelen: SocklenT,
            msgIov: MutPtr,
            msgIovlen: CInt,
            msgControl: MutPtr,
            msgControllen: SocklenT,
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

public open class DlInfo internal constructor(
    public var dliFname: UByteArray,
    dliFbaseCtorArg: MutPtr,
    dliSnameCtorArg: ConstPtr,
    dliSaddrCtorArg: MutPtr,
) {
    public var dliFbase: MutPtr = dliFbaseCtorArg
        internal set

    public var dliSname: ConstPtr = dliSnameCtorArg
        internal set

    public var dliSaddr: MutPtr = dliSaddrCtorArg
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
                            FieldSpec("dliFname", ((PATH_MAX).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("dliFbase", 8L, 8L),
                            FieldSpec("dliSname", 8L, 8L),
                            FieldSpec("dliSaddr", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DlInfo(
                        (PrimitiveArrayLayouts.uByteArray(PATH_MAX)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dliFbase")),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dliSname")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dliSaddr")),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(PATH_MAX)).writeNative(addr, value.dliFname)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dliFbase"), value.dliFbase)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dliSname"), value.dliSname)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dliSaddr"), value.dliSaddr)
                },
            )

        public fun typeLayout(): StructTypeLayout<DlInfo> = TYPE_LAYOUT

        public operator fun invoke(
            dliFname: UByteArray,
            dliFbase: MutPtr,
            dliSname: ConstPtr,
            dliSaddr: MutPtr,
        ): DlInfo =
            DlInfo(
                dliFname = dliFname,
                dliFbaseCtorArg = dliFbase,
                dliSnameCtorArg = dliSname,
                dliSaddrCtorArg = dliSaddr,
            )
    }
}

public open class In6Pktinfo(
    public var ipi6Addr: In6Addr,
    public var ipi6Ifindex: kotlin.UInt,
) {
    public open fun clone(): In6Pktinfo = In6Pktinfo(ipi6Addr, ipi6Ifindex)

    override fun toString(): String = "In6Pktinfo(ipi6Addr=$ipi6Addr, ipi6Ifindex=$ipi6Ifindex)"

    public companion object
}

public open class SockaddrIn6(
    public var sin6Family: SaFamilyT,
    public var sin6Port: InPortT,
    public var sin6Flowinfo: kotlin.UInt,
    public var sin6Addr: In6Addr,
    public var sin6ScopeId: kotlin.UInt,
) {
    public open fun clone(): SockaddrIn6 = SockaddrIn6(sin6Family, sin6Port, sin6Flowinfo, sin6Addr, sin6ScopeId)

    override fun toString(): String = "SockaddrIn6(sin6Family=$sin6Family, sin6Port=$sin6Port, sin6Flowinfo=$sin6Flowinfo, sin6Addr=$sin6Addr, sin6ScopeId=$sin6ScopeId)"

    public companion object
}

public open class IpMreqSource(
    public var imrMultiaddr: InAddr,
    public var imrSourceaddr: InAddr,
    public var imrInterface: InAddr,
) {
    public open fun clone(): IpMreqSource = IpMreqSource(imrMultiaddr, imrSourceaddr, imrInterface)

    override fun toString(): String = "IpMreqSource(imrMultiaddr=$imrMultiaddr, imrSourceaddr=$imrSourceaddr, imrInterface=$imrInterface)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IpMreqSource> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IpMreqSource",
                    fields =
                        listOf(
                            FieldSpec("imrMultiaddr", 4L, 4L),
                            FieldSpec("imrSourceaddr", 4L, 4L),
                            FieldSpec("imrInterface", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IpMreqSource(
                        (InAddr.typeLayout()).readNative(addr),
                        (InAddr.typeLayout()).readNative(addr + 4L),
                        (InAddr.typeLayout()).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (InAddr.typeLayout()).writeNative(addr, value.imrMultiaddr)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.imrSourceaddr)
                    (InAddr.typeLayout()).writeNative(addr + 8L, value.imrInterface)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpMreqSource> = TYPE_LAYOUT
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
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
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
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.aiAddrlen)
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
    public var intNCsPrecedes: CChar,
    public var intNSepBySpace: CChar,
    public var intNSignPosn: CChar,
    public var intPCsPrecedes: CChar,
    public var intPSepBySpace: CChar,
    public var intPSignPosn: CChar,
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

    public open fun clone(): Lconv = Lconv(decimalPoint, thousandsSep, grouping, intCurrSymbol, currencySymbol, monDecimalPoint, monThousandsSep, monGrouping, positiveSign, negativeSign, intFracDigits, fracDigits, pCsPrecedes, pSepBySpace, nCsPrecedes, nSepBySpace, pSignPosn, nSignPosn, intNCsPrecedes, intNSepBySpace, intNSignPosn, intPCsPrecedes, intPSepBySpace, intPSignPosn)

    override fun toString(): String = "Lconv(decimalPoint=$decimalPoint, thousandsSep=$thousandsSep, grouping=$grouping, intCurrSymbol=$intCurrSymbol, currencySymbol=$currencySymbol, monDecimalPoint=$monDecimalPoint, monThousandsSep=$monThousandsSep, monGrouping=$monGrouping, positiveSign=$positiveSign, negativeSign=$negativeSign, intFracDigits=$intFracDigits, fracDigits=$fracDigits, pCsPrecedes=$pCsPrecedes, pSepBySpace=$pSepBySpace, nCsPrecedes=$nCsPrecedes, nSepBySpace=$nSepBySpace, pSignPosn=$pSignPosn, nSignPosn=$nSignPosn, intNCsPrecedes=$intNCsPrecedes, intNSepBySpace=$intNSepBySpace, intNSignPosn=$intNSignPosn, intPCsPrecedes=$intPCsPrecedes, intPSepBySpace=$intPSepBySpace, intPSignPosn=$intPSignPosn)"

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
                            FieldSpec("intNCsPrecedes", 1L, 1L),
                            FieldSpec("intNSepBySpace", 1L, 1L),
                            FieldSpec("intNSignPosn", 1L, 1L),
                            FieldSpec("intPCsPrecedes", 1L, 1L),
                            FieldSpec("intPSepBySpace", 1L, 1L),
                            FieldSpec("intPSignPosn", 1L, 1L),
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
                    (PrimitiveLayouts.U8).writeNative(addr + 88L, value.intNCsPrecedes)
                    (PrimitiveLayouts.U8).writeNative(addr + 89L, value.intNSepBySpace)
                    (PrimitiveLayouts.U8).writeNative(addr + 90L, value.intNSignPosn)
                    (PrimitiveLayouts.U8).writeNative(addr + 91L, value.intPCsPrecedes)
                    (PrimitiveLayouts.U8).writeNative(addr + 92L, value.intPSepBySpace)
                    (PrimitiveLayouts.U8).writeNative(addr + 93L, value.intPSignPosn)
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
            intNCsPrecedes: CChar,
            intNSepBySpace: CChar,
            intNSignPosn: CChar,
            intPCsPrecedes: CChar,
            intPSepBySpace: CChar,
            intPSignPosn: CChar,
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
                intNCsPrecedes = intNCsPrecedes,
                intNSepBySpace = intNSepBySpace,
                intNSignPosn = intNSignPosn,
                intPCsPrecedes = intPCsPrecedes,
                intPSepBySpace = intPSepBySpace,
                intPSignPosn = intPSignPosn,
            )
    }
}

public open class Termios(
    public var cIflag: TcflagT,
    public var cOflag: TcflagT,
    public var cCflag: TcflagT,
    public var cLflag: TcflagT,
    public var cLine: CChar,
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

public open class Flock(
    public var lType: CShort,
    public var lWhence: CShort,
    public var lStart: OffT,
    public var lLen: OffT,
    public var lPid: PidT,
) {
    public open fun clone(): Flock = Flock(lType, lWhence, lStart, lLen, lPid)

    override fun toString(): String = "Flock(lType=$lType, lWhence=$lWhence, lStart=$lStart, lLen=$lLen, lPid=$lPid)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Flock> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Flock",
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
                    Flock(
                        (PrimitiveLayouts.I16).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 2L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I16).writeNative(addr, value.lType)
                    (PrimitiveLayouts.I16).writeNative(addr + 2L, value.lWhence)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.lStart)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.lLen)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.lPid)
                },
            )

        public fun typeLayout(): StructTypeLayout<Flock> = TYPE_LAYOUT
    }
}

public open class Hostent internal constructor(
    hNameCtorArg: ConstPtr,
    hAliasesCtorArg: MutPtr,
    public var hAddrtype: CShort,
    public var hLength: CShort,
    hAddrListCtorArg: MutPtr,
) {
    public var hName: ConstPtr = hNameCtorArg
        internal set

    public var hAliases: MutPtr = hAliasesCtorArg
        internal set

    public var hAddrList: MutPtr = hAddrListCtorArg
        internal set

    public open fun clone(): Hostent = Hostent(hName, hAliases, hAddrtype, hLength, hAddrList)

    override fun toString(): String = "Hostent(hName=$hName, hAliases=$hAliases, hAddrtype=$hAddrtype, hLength=$hLength, hAddrList=$hAddrList)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Hostent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Hostent",
                    fields =
                        listOf(
                            FieldSpec("hName", 8L, 8L),
                            FieldSpec("hAliases", 8L, 8L),
                            FieldSpec("hAddrtype", 2L, 2L),
                            FieldSpec("hLength", 2L, 2L),
                            FieldSpec("hAddrList", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Hostent(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.I16).readNative(addr + 16L),
                        (PrimitiveLayouts.I16).readNative(addr + 18L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.hName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.hAliases)
                    (PrimitiveLayouts.I16).writeNative(addr + 16L, value.hAddrtype)
                    (PrimitiveLayouts.I16).writeNative(addr + 18L, value.hLength)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.hAddrList)
                },
            )

        public fun typeLayout(): StructTypeLayout<Hostent> = TYPE_LAYOUT

        public operator fun invoke(
            hName: ConstPtr,
            hAliases: MutPtr,
            hAddrtype: CShort,
            hLength: CShort,
            hAddrList: MutPtr,
        ): Hostent =
            Hostent(
                hNameCtorArg = hName,
                hAliasesCtorArg = hAliases,
                hAddrtype = hAddrtype,
                hLength = hLength,
                hAddrListCtorArg = hAddrList,
            )
    }
}

public open class Linger(
    public var lOnoff: CUshort,
    public var lLinger: CUshort,
) {
    public open fun clone(): Linger = Linger(lOnoff, lLinger)

    override fun toString(): String = "Linger(lOnoff=$lOnoff, lLinger=$lLinger)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Linger> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Linger",
                    fields =
                        listOf(
                            FieldSpec("lOnoff", 2L, 2L),
                            FieldSpec("lLinger", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Linger(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.lOnoff)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.lLinger)
                },
            )

        public fun typeLayout(): StructTypeLayout<Linger> = TYPE_LAYOUT
    }
}

public open class FdSet(
    public var fdsBits: ULongArray,
) {
    public open fun clone(): FdSet = FdSet(fdsBits)

    override fun toString(): String = "FdSet(fdsBits=$fdsBits)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FdSet> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FdSet",
                    fields =
                        listOf(
                            FieldSpec("fdsBits", ((FD_SETSIZE / sizeOf<CUlong>(typeLayoutT = PrimitiveLayouts.U64) / 8).toLong() * (PrimitiveLayouts.U64).strideBytes), 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FdSet(
                        (PrimitiveArrayLayouts.uLongArray(FD_SETSIZE / sizeOf<CUlong>(typeLayoutT = PrimitiveLayouts.U64) / 8)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(FD_SETSIZE / sizeOf<CUlong>(typeLayoutT = PrimitiveLayouts.U64) / 8)).writeNative(addr, value.fdsBits)
                },
            )

        public fun typeLayout(): StructTypeLayout<FdSet> = TYPE_LAYOUT
    }
}

public open class UcFpxreg(
    public var significand: UShortArray,
    public var exponent: kotlin.UShort,
    public var padding: UShortArray,
) {
    public open fun clone(): UcFpxreg = UcFpxreg(significand, exponent, padding)

    override fun toString(): String = "UcFpxreg(significand=$significand, exponent=$exponent, padding=$padding)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UcFpxreg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UcFpxreg",
                    fields =
                        listOf(
                            FieldSpec("significand", 8L, 2L),
                            FieldSpec("exponent", 2L, 2L),
                            FieldSpec("padding", 6L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UcFpxreg(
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

        public fun typeLayout(): StructTypeLayout<UcFpxreg> = TYPE_LAYOUT
    }
}

public open class UcXmmreg(
    public var element: UIntArray,
) {
    public open fun clone(): UcXmmreg = UcXmmreg(element)

    override fun toString(): String = "UcXmmreg(element=$element)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UcXmmreg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UcXmmreg",
                    fields =
                        listOf(
                            FieldSpec("element", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UcXmmreg(
                        (PrimitiveArrayLayouts.uIntArray(4)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(4)).writeNative(addr, value.element)
                },
            )

        public fun typeLayout(): StructTypeLayout<UcXmmreg> = TYPE_LAYOUT
    }
}

public open class Fpstate(
    public var cwd: kotlin.UShort,
    public var swd: kotlin.UShort,
    public var ftw: kotlin.UShort,
    public var fop: kotlin.UShort,
    public var rip: kotlin.ULong,
    public var rdp: kotlin.ULong,
    public var mxcsr: kotlin.UInt,
    public var mxcrMask: kotlin.UInt,
    public var st: List<UcFpxreg>,
    public var xmm: List<UcXmmreg>,
    public var padding: UIntArray,
) {
    public open fun clone(): Fpstate = Fpstate(cwd, swd, ftw, fop, rip, rdp, mxcsr, mxcrMask, st, xmm, padding)

    override fun toString(): String = "Fpstate(cwd=$cwd, swd=$swd, ftw=$ftw, fop=$fop, rip=$rip, rdp=$rdp, mxcsr=$mxcsr, mxcrMask=$mxcrMask, st=$st, xmm=$xmm, padding=$padding)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Fpstate> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Fpstate",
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
                            FieldSpec("padding", 96L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Fpstate(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (fixedListTypeLayout(UcFpxreg.typeLayout(), 8)).readNative(addr + 32L),
                        (fixedListTypeLayout(UcXmmreg.typeLayout(), 16)).readNative(addr + 160L),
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
                    (fixedListTypeLayout(UcFpxreg.typeLayout(), 8)).writeNative(addr + 32L, value.st)
                    (fixedListTypeLayout(UcXmmreg.typeLayout(), 16)).writeNative(addr + 160L, value.xmm)
                    (PrimitiveArrayLayouts.uIntArray(24)).writeNative(addr + 416L, value.padding)
                },
            )

        public fun typeLayout(): StructTypeLayout<Fpstate> = TYPE_LAYOUT
    }
}

public open class McontextT(
    public var p1home: kotlin.ULong,
    public var p2home: kotlin.ULong,
    public var p3home: kotlin.ULong,
    public var p4home: kotlin.ULong,
    public var p5home: kotlin.ULong,
    public var p6home: kotlin.ULong,
    public var ctxflags: kotlin.UInt,
    public var mxcsr: kotlin.UInt,
    public var cs: kotlin.UShort,
    public var ds: kotlin.UShort,
    public var es: kotlin.UShort,
    public var fs: kotlin.UShort,
    public var gs: kotlin.UShort,
    public var ss: kotlin.UShort,
    public var eflags: kotlin.UInt,
    public var dr0: kotlin.ULong,
    public var dr1: kotlin.ULong,
    public var dr2: kotlin.ULong,
    public var dr3: kotlin.ULong,
    public var dr6: kotlin.ULong,
    public var dr7: kotlin.ULong,
    public var rax: kotlin.ULong,
    public var rcx: kotlin.ULong,
    public var rdx: kotlin.ULong,
    public var rbx: kotlin.ULong,
    public var rsp: kotlin.ULong,
    public var rbp: kotlin.ULong,
    public var rsi: kotlin.ULong,
    public var rdi: kotlin.ULong,
    public var r8: kotlin.ULong,
    public var r9: kotlin.ULong,
    public var r10: kotlin.ULong,
    public var r11: kotlin.ULong,
    public var r12: kotlin.ULong,
    public var r13: kotlin.ULong,
    public var r14: kotlin.ULong,
    public var r15: kotlin.ULong,
    public var rip: kotlin.ULong,
    public var fpregs: Fpstate,
    public var vregs: ULongArray,
    public var vcx: kotlin.ULong,
    public var dbc: kotlin.ULong,
    public var btr: kotlin.ULong,
    public var bfr: kotlin.ULong,
    public var etr: kotlin.ULong,
    public var efr: kotlin.ULong,
    public var oldmask: kotlin.ULong,
    public var cr2: kotlin.ULong,
) {
    public open fun clone(): McontextT = McontextT(p1home, p2home, p3home, p4home, p5home, p6home, ctxflags, mxcsr, cs, ds, es, fs, gs, ss, eflags, dr0, dr1, dr2, dr3, dr6, dr7, rax, rcx, rdx, rbx, rsp, rbp, rsi, rdi, r8, r9, r10, r11, r12, r13, r14, r15, rip, fpregs, vregs, vcx, dbc, btr, bfr, etr, efr, oldmask, cr2)

    override fun toString(): String = "McontextT(p1home=$p1home, p2home=$p2home, p3home=$p3home, p4home=$p4home, p5home=$p5home, p6home=$p6home, ctxflags=$ctxflags, mxcsr=$mxcsr, cs=$cs, ds=$ds, es=$es, fs=$fs, gs=$gs, ss=$ss, eflags=$eflags, dr0=$dr0, dr1=$dr1, dr2=$dr2, dr3=$dr3, dr6=$dr6, dr7=$dr7, rax=$rax, rcx=$rcx, rdx=$rdx, rbx=$rbx, rsp=$rsp, rbp=$rbp, rsi=$rsi, rdi=$rdi, r8=$r8, r9=$r9, r10=$r10, r11=$r11, r12=$r12, r13=$r13, r14=$r14, r15=$r15, rip=$rip, fpregs=$fpregs, vregs=$vregs, vcx=$vcx, dbc=$dbc, btr=$btr, bfr=$bfr, etr=$etr, efr=$efr, oldmask=$oldmask, cr2=$cr2)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
                    fields =
                        listOf(
                            FieldSpec("p1home", 8L, 8L),
                            FieldSpec("p2home", 8L, 8L),
                            FieldSpec("p3home", 8L, 8L),
                            FieldSpec("p4home", 8L, 8L),
                            FieldSpec("p5home", 8L, 8L),
                            FieldSpec("p6home", 8L, 8L),
                            FieldSpec("ctxflags", 4L, 4L),
                            FieldSpec("mxcsr", 4L, 4L),
                            FieldSpec("cs", 2L, 2L),
                            FieldSpec("ds", 2L, 2L),
                            FieldSpec("es", 2L, 2L),
                            FieldSpec("fs", 2L, 2L),
                            FieldSpec("gs", 2L, 2L),
                            FieldSpec("ss", 2L, 2L),
                            FieldSpec("eflags", 4L, 4L),
                            FieldSpec("dr0", 8L, 8L),
                            FieldSpec("dr1", 8L, 8L),
                            FieldSpec("dr2", 8L, 8L),
                            FieldSpec("dr3", 8L, 8L),
                            FieldSpec("dr6", 8L, 8L),
                            FieldSpec("dr7", 8L, 8L),
                            FieldSpec("rax", 8L, 8L),
                            FieldSpec("rcx", 8L, 8L),
                            FieldSpec("rdx", 8L, 8L),
                            FieldSpec("rbx", 8L, 8L),
                            FieldSpec("rsp", 8L, 8L),
                            FieldSpec("rbp", 8L, 8L),
                            FieldSpec("rsi", 8L, 8L),
                            FieldSpec("rdi", 8L, 8L),
                            FieldSpec("r8", 8L, 8L),
                            FieldSpec("r9", 8L, 8L),
                            FieldSpec("r10", 8L, 8L),
                            FieldSpec("r11", 8L, 8L),
                            FieldSpec("r12", 8L, 8L),
                            FieldSpec("r13", 8L, 8L),
                            FieldSpec("r14", 8L, 8L),
                            FieldSpec("r15", 8L, 8L),
                            FieldSpec("rip", 8L, 8L),
                            FieldSpec("fpregs", 512L, 8L),
                            FieldSpec("vregs", 416L, 8L),
                            FieldSpec("vcx", 8L, 8L),
                            FieldSpec("dbc", 8L, 8L),
                            FieldSpec("btr", 8L, 8L),
                            FieldSpec("bfr", 8L, 8L),
                            FieldSpec("etr", 8L, 8L),
                            FieldSpec("efr", 8L, 8L),
                            FieldSpec("oldmask", 8L, 8L),
                            FieldSpec("cr2", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 16L,
                ),
                { addr ->
                    McontextT(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 48L),
                        (PrimitiveLayouts.U32).readNative(addr + 52L),
                        (PrimitiveLayouts.U16).readNative(addr + 56L),
                        (PrimitiveLayouts.U16).readNative(addr + 58L),
                        (PrimitiveLayouts.U16).readNative(addr + 60L),
                        (PrimitiveLayouts.U16).readNative(addr + 62L),
                        (PrimitiveLayouts.U16).readNative(addr + 64L),
                        (PrimitiveLayouts.U16).readNative(addr + 66L),
                        (PrimitiveLayouts.U32).readNative(addr + 68L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveLayouts.U64).readNative(addr + 104L),
                        (PrimitiveLayouts.U64).readNative(addr + 112L),
                        (PrimitiveLayouts.U64).readNative(addr + 120L),
                        (PrimitiveLayouts.U64).readNative(addr + 128L),
                        (PrimitiveLayouts.U64).readNative(addr + 136L),
                        (PrimitiveLayouts.U64).readNative(addr + 144L),
                        (PrimitiveLayouts.U64).readNative(addr + 152L),
                        (PrimitiveLayouts.U64).readNative(addr + 160L),
                        (PrimitiveLayouts.U64).readNative(addr + 168L),
                        (PrimitiveLayouts.U64).readNative(addr + 176L),
                        (PrimitiveLayouts.U64).readNative(addr + 184L),
                        (PrimitiveLayouts.U64).readNative(addr + 192L),
                        (PrimitiveLayouts.U64).readNative(addr + 200L),
                        (PrimitiveLayouts.U64).readNative(addr + 208L),
                        (PrimitiveLayouts.U64).readNative(addr + 216L),
                        (PrimitiveLayouts.U64).readNative(addr + 224L),
                        (PrimitiveLayouts.U64).readNative(addr + 232L),
                        (PrimitiveLayouts.U64).readNative(addr + 240L),
                        (PrimitiveLayouts.U64).readNative(addr + 248L),
                        (Fpstate.typeLayout()).readNative(addr + 256L),
                        (PrimitiveArrayLayouts.uLongArray(52)).readNative(addr + 768L),
                        (PrimitiveLayouts.U64).readNative(addr + 1184L),
                        (PrimitiveLayouts.U64).readNative(addr + 1192L),
                        (PrimitiveLayouts.U64).readNative(addr + 1200L),
                        (PrimitiveLayouts.U64).readNative(addr + 1208L),
                        (PrimitiveLayouts.U64).readNative(addr + 1216L),
                        (PrimitiveLayouts.U64).readNative(addr + 1224L),
                        (PrimitiveLayouts.U64).readNative(addr + 1232L),
                        (PrimitiveLayouts.U64).readNative(addr + 1240L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.p1home)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.p2home)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.p3home)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.p4home)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.p5home)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.p6home)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.ctxflags)
                    (PrimitiveLayouts.U32).writeNative(addr + 52L, value.mxcsr)
                    (PrimitiveLayouts.U16).writeNative(addr + 56L, value.cs)
                    (PrimitiveLayouts.U16).writeNative(addr + 58L, value.ds)
                    (PrimitiveLayouts.U16).writeNative(addr + 60L, value.es)
                    (PrimitiveLayouts.U16).writeNative(addr + 62L, value.fs)
                    (PrimitiveLayouts.U16).writeNative(addr + 64L, value.gs)
                    (PrimitiveLayouts.U16).writeNative(addr + 66L, value.ss)
                    (PrimitiveLayouts.U32).writeNative(addr + 68L, value.eflags)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.dr0)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.dr1)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.dr2)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.dr3)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.dr6)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.dr7)
                    (PrimitiveLayouts.U64).writeNative(addr + 120L, value.rax)
                    (PrimitiveLayouts.U64).writeNative(addr + 128L, value.rcx)
                    (PrimitiveLayouts.U64).writeNative(addr + 136L, value.rdx)
                    (PrimitiveLayouts.U64).writeNative(addr + 144L, value.rbx)
                    (PrimitiveLayouts.U64).writeNative(addr + 152L, value.rsp)
                    (PrimitiveLayouts.U64).writeNative(addr + 160L, value.rbp)
                    (PrimitiveLayouts.U64).writeNative(addr + 168L, value.rsi)
                    (PrimitiveLayouts.U64).writeNative(addr + 176L, value.rdi)
                    (PrimitiveLayouts.U64).writeNative(addr + 184L, value.r8)
                    (PrimitiveLayouts.U64).writeNative(addr + 192L, value.r9)
                    (PrimitiveLayouts.U64).writeNative(addr + 200L, value.r10)
                    (PrimitiveLayouts.U64).writeNative(addr + 208L, value.r11)
                    (PrimitiveLayouts.U64).writeNative(addr + 216L, value.r12)
                    (PrimitiveLayouts.U64).writeNative(addr + 224L, value.r13)
                    (PrimitiveLayouts.U64).writeNative(addr + 232L, value.r14)
                    (PrimitiveLayouts.U64).writeNative(addr + 240L, value.r15)
                    (PrimitiveLayouts.U64).writeNative(addr + 248L, value.rip)
                    (Fpstate.typeLayout()).writeNative(addr + 256L, value.fpregs)
                    (PrimitiveArrayLayouts.uLongArray(52)).writeNative(addr + 768L, value.vregs)
                    (PrimitiveLayouts.U64).writeNative(addr + 1184L, value.vcx)
                    (PrimitiveLayouts.U64).writeNative(addr + 1192L, value.dbc)
                    (PrimitiveLayouts.U64).writeNative(addr + 1200L, value.btr)
                    (PrimitiveLayouts.U64).writeNative(addr + 1208L, value.bfr)
                    (PrimitiveLayouts.U64).writeNative(addr + 1216L, value.etr)
                    (PrimitiveLayouts.U64).writeNative(addr + 1224L, value.efr)
                    (PrimitiveLayouts.U64).writeNative(addr + 1232L, value.oldmask)
                    (PrimitiveLayouts.U64).writeNative(addr + 1240L, value.cr2)
                },
            )

        public fun typeLayout(): StructTypeLayout<McontextT> = TYPE_LAYOUT
    }
}

public open class Sigevent internal constructor(
    public var sigevValue: Sigval,
    public var sigevSigno: CInt,
    public var sigevNotify: CInt,
    public var sigevNotifyFunction: CFnPtr?,
    sigevNotifyAttributesCtorArg: MutPtr,
) {
    public var sigevNotifyAttributes: MutPtr = sigevNotifyAttributesCtorArg
        internal set

    public open fun clone(): Sigevent = Sigevent(sigevValue, sigevSigno, sigevNotify, sigevNotifyFunction, sigevNotifyAttributes)

    override fun toString(): String = "Sigevent(sigevValue=$sigevValue, sigevSigno=$sigevSigno, sigevNotify=$sigevNotify, sigevNotifyFunction=$sigevNotifyFunction, sigevNotifyAttributes=$sigevNotifyAttributes)"

    public companion object {
        public operator fun invoke(
            sigevValue: Sigval,
            sigevSigno: CInt,
            sigevNotify: CInt,
            sigevNotifyFunction: CFnPtr?,
            sigevNotifyAttributes: MutPtr,
        ): Sigevent =
            Sigevent(
                sigevValue = sigevValue,
                sigevSigno = sigevSigno,
                sigevNotify = sigevNotify,
                sigevNotifyFunction = sigevNotifyFunction,
                sigevNotifyAttributesCtorArg = sigevNotifyAttributes,
            )
    }
}

public open class UcontextT internal constructor(
    ucMcontextCtorArg: McontextT,
    ucLinkCtorArg: MutPtr,
    public var ucSigmask: SigsetT,
    public var ucStack: StackT,
    public var ucFlags: CUlong,
) {
    public var ucMcontext: McontextT = ucMcontextCtorArg
        internal set

    public var ucLink: MutPtr = ucLinkCtorArg
        internal set

    public open fun clone(): UcontextT = UcontextT(ucMcontext, ucLink, ucSigmask, ucStack, ucFlags)

    override fun toString(): String = "UcontextT(ucMcontext=$ucMcontext, ucLink=$ucLink, ucSigmask=$ucSigmask, ucStack=$ucStack, ucFlags=$ucFlags)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UcontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UcontextT",
                    fields =
                        listOf(
                            FieldSpec("ucMcontext", 1248L, 16L),
                            FieldSpec("ucLink", 8L, 8L),
                            FieldSpec("ucSigmask", 8L, 8L),
                            FieldSpec("ucStack", 24L, 8L),
                            FieldSpec("ucFlags", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 8L,
                ),
                { addr ->
                    UcontextT(
                        (McontextT.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 1248L),
                        (PrimitiveLayouts.U64).readNative(addr + 1256L),
                        (StackT.typeLayout()).readNative(addr + 1264L),
                        (PrimitiveLayouts.U64).readNative(addr + 1288L),
                    )
                },
                { addr, value ->
                    (McontextT.typeLayout()).writeNative(addr, value.ucMcontext)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 1248L, value.ucLink)
                    (PrimitiveLayouts.U64).writeNative(addr + 1256L, value.ucSigmask)
                    (StackT.typeLayout()).writeNative(addr + 1264L, value.ucStack)
                    (PrimitiveLayouts.U64).writeNative(addr + 1288L, value.ucFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<UcontextT> = TYPE_LAYOUT

        public operator fun invoke(
            ucMcontext: McontextT,
            ucLink: MutPtr,
            ucSigmask: SigsetT,
            ucStack: StackT,
            ucFlags: CUlong,
        ): UcontextT =
            UcontextT(
                ucMcontextCtorArg = ucMcontext,
                ucLinkCtorArg = ucLink,
                ucSigmask = ucSigmask,
                ucStack = ucStack,
                ucFlags = ucFlags,
            )
    }
}

public open class Sockaddr(
    public var saFamily: SaFamilyT,
    public var saData: UByteArray,
) {
    public open fun clone(): Sockaddr = Sockaddr(saFamily, saData)

    override fun toString(): String = "Sockaddr(saFamily=$saFamily, saData=$saData)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sockaddr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sockaddr",
                    fields =
                        listOf(
                            FieldSpec("saFamily", 2L, 2L),
                            FieldSpec("saData", 14L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sockaddr(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(14)).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.saFamily)
                    (PrimitiveArrayLayouts.uByteArray(14)).writeNative(addr + 2L, value.saData)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sockaddr> = TYPE_LAYOUT
    }
}

public open class SockaddrStorage(
    public var ssFamily: SaFamilyT,
    public var ssPad1: UByteArray,
    public var ssAlign: Long,
    public var ssPad2: UByteArray,
) {
    public open fun clone(): SockaddrStorage = SockaddrStorage(ssFamily, ssPad1, ssAlign, ssPad2)

    override fun toString(): String = "SockaddrStorage(ssFamily=$ssFamily, ssPad1=$ssPad1, ssAlign=$ssAlign, ssPad2=$ssPad2)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrStorage> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrStorage",
                    fields =
                        listOf(
                            FieldSpec("ssFamily", 2L, 2L),
                            FieldSpec("ssPad1", 6L, 1L),
                            FieldSpec("ssAlign", 8L, 8L),
                            FieldSpec("ssPad2", 112L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrStorage(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(6)).readNative(addr + 2L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uByteArray(112)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.ssFamily)
                    (PrimitiveArrayLayouts.uByteArray(6)).writeNative(addr + 2L, value.ssPad1)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.ssAlign)
                    (PrimitiveArrayLayouts.uByteArray(112)).writeNative(addr + 16L, value.ssPad2)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrStorage> = TYPE_LAYOUT
    }
}

public open class Stat(
    public var stDev: DevT,
    public var stIno: InoT,
    public var stMode: ModeT,
    public var stNlink: NlinkT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stRdev: DevT,
    public var stSize: OffT,
    public var stAtime: TimeT,
    public var stAtimeNsec: CLong,
    public var stMtime: TimeT,
    public var stMtimeNsec: CLong,
    public var stCtime: TimeT,
    public var stCtimeNsec: CLong,
    public var stBlksize: BlksizeT,
    public var stBlocks: BlkcntT,
    public var stBirthtime: TimeT,
    public var stBirthtimeNsec: CLong,
) {
    public open fun clone(): Stat = Stat(stDev, stIno, stMode, stNlink, stUid, stGid, stRdev, stSize, stAtime, stAtimeNsec, stMtime, stMtimeNsec, stCtime, stCtimeNsec, stBlksize, stBlocks, stBirthtime, stBirthtimeNsec)

    override fun toString(): String = "Stat(stDev=$stDev, stIno=$stIno, stMode=$stMode, stNlink=$stNlink, stUid=$stUid, stGid=$stGid, stRdev=$stRdev, stSize=$stSize, stAtime=$stAtime, stAtimeNsec=$stAtimeNsec, stMtime=$stMtime, stMtimeNsec=$stMtimeNsec, stCtime=$stCtime, stCtimeNsec=$stCtimeNsec, stBlksize=$stBlksize, stBlocks=$stBlocks, stBirthtime=$stBirthtime, stBirthtimeNsec=$stBirthtimeNsec)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stDev", 4L, 4L),
                            FieldSpec("stIno", 8L, 8L),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stNlink", 2L, 2L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", 4L, 4L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stAtime", 8L, 8L),
                            FieldSpec("stAtimeNsec", 8L, 8L),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", 8L, 8L),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", 8L, 8L),
                            FieldSpec("stBlksize", 4L, 4L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stBirthtime", 8L, 8L),
                            FieldSpec("stBirthtimeNsec", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.I64).readNative(addr + 88L),
                        (PrimitiveLayouts.I32).readNative(addr + 96L),
                        (PrimitiveLayouts.I64).readNative(addr + 104L),
                        (PrimitiveLayouts.I64).readNative(addr + 112L),
                        (PrimitiveLayouts.I64).readNative(addr + 120L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.stIno)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.stMode)
                    (PrimitiveLayouts.U16).writeNative(addr + 20L, value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.stGid)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.stRdev)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.stSize)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.stAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.stAtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.stMtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.stMtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.stCtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 88L, value.stCtimeNsec)
                    (PrimitiveLayouts.I32).writeNative(addr + 96L, value.stBlksize)
                    (PrimitiveLayouts.I64).writeNative(addr + 104L, value.stBlocks)
                    (PrimitiveLayouts.I64).writeNative(addr + 112L, value.stBirthtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 120L, value.stBirthtimeNsec)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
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

public open class InPktinfo(
    public var ipiAddr: InAddr,
    public var ipiIfindex: kotlin.UInt,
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

public open class SockaddrIn(
    public var sinFamily: SaFamilyT,
    public var sinPort: InPortT,
    public var sinAddr: InAddr,
    public var sinZero: UByteArray,
) {
    public open fun clone(): SockaddrIn = SockaddrIn(sinFamily, sinPort, sinAddr, sinZero)

    override fun toString(): String = "SockaddrIn(sinFamily=$sinFamily, sinPort=$sinPort, sinAddr=$sinAddr, sinZero=$sinZero)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrIn> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrIn",
                    fields =
                        listOf(
                            FieldSpec("sinFamily", 2L, 2L),
                            FieldSpec("sinPort", 2L, 2L),
                            FieldSpec("sinAddr", 4L, 4L),
                            FieldSpec("sinZero", 8L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrIn(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (InAddr.typeLayout()).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uByteArray(8)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sinFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sinPort)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.sinAddr)
                    (PrimitiveArrayLayouts.uByteArray(8)).writeNative(addr + 8L, value.sinZero)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrIn> = TYPE_LAYOUT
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
) {
    public open fun clone(): Statvfs = Statvfs(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fFlag, fNamemax)

    override fun toString(): String = "Statvfs(fBsize=$fBsize, fFrsize=$fFrsize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFavail=$fFavail, fFsid=$fFsid, fFlag=$fFlag, fNamemax=$fNamemax)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statvfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statvfs",
                    fields =
                        listOf(
                            FieldSpec("fBsize", 8L, 8L),
                            FieldSpec("fFrsize", 8L, 8L),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFavail", 8L, 8L),
                            FieldSpec("fFsid", 8L, 8L),
                            FieldSpec("fFlag", 8L, 8L),
                            FieldSpec("fNamemax", 8L, 8L),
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
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.fBsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.fFrsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.fBavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.fFiles)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.fFfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.fFavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.fFsid)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.fFlag)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.fNamemax)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs> = TYPE_LAYOUT
    }
}

public open class Statfs(
    public var fType: CLong,
    public var fBsize: CLong,
    public var fBlocks: CLong,
    public var fBfree: CLong,
    public var fBavail: CLong,
    public var fFiles: CLong,
    public var fFfree: CLong,
    public var fFsid: CLong,
    public var fNamelen: CLong,
    public var fSpare: LongArray,
) {
    public open fun clone(): Statfs = Statfs(fType, fBsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid, fNamelen, fSpare)

    override fun toString(): String = "Statfs(fType=$fType, fBsize=$fBsize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFsid=$fFsid, fNamelen=$fNamelen, fSpare=$fSpare)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs",
                    fields =
                        listOf(
                            FieldSpec("fType", 8L, 8L),
                            FieldSpec("fBsize", 8L, 8L),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFsid", 8L, 8L),
                            FieldSpec("fNamelen", 8L, 8L),
                            FieldSpec("fSpare", 48L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveArrayLayouts.longArray(6)).readNative(addr + 72L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.fType)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.fBsize)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.fBlocks)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.fBfree)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.fBavail)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.fFiles)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.fFfree)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.fFsid)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.fNamelen)
                    (PrimitiveArrayLayouts.longArray(6)).writeNative(addr + 72L, value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statfs> = TYPE_LAYOUT
    }
}

public open class SockaddrUn(
    public var sunFamily: SaFamilyT,
    public var sunPath: UByteArray,
) {
    public open fun clone(): SockaddrUn = SockaddrUn(sunFamily, sunPath)

    override fun toString(): String = "SockaddrUn(sunFamily=$sunFamily, sunPath=$sunPath)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrUn> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrUn",
                    fields =
                        listOf(
                            FieldSpec("sunFamily", 2L, 2L),
                            FieldSpec("sunPath", 108L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrUn(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(108)).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sunFamily)
                    (PrimitiveArrayLayouts.uByteArray(108)).writeNative(addr + 2L, value.sunPath)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrUn> = TYPE_LAYOUT
    }
}

public open class Utsname(
    public var sysname: UByteArray,
    public var nodename: UByteArray,
    public var release: UByteArray,
    public var version: UByteArray,
    public var machine: UByteArray,
    public var domainname: UByteArray,
) {
    public open fun clone(): Utsname = Utsname(sysname, nodename, release, version, machine, domainname)

    override fun toString(): String = "Utsname(sysname=$sysname, nodename=$nodename, release=$release, version=$version, machine=$machine, domainname=$domainname)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utsname> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utsname",
                    fields =
                        listOf(
                            FieldSpec("sysname", 66L, 1L),
                            FieldSpec("nodename", 65L, 1L),
                            FieldSpec("release", 65L, 1L),
                            FieldSpec("version", 65L, 1L),
                            FieldSpec("machine", 65L, 1L),
                            FieldSpec("domainname", 65L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utsname(
                        (PrimitiveArrayLayouts.uByteArray(66)).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(65)).readNative(addr + 66L),
                        (PrimitiveArrayLayouts.uByteArray(65)).readNative(addr + 131L),
                        (PrimitiveArrayLayouts.uByteArray(65)).readNative(addr + 196L),
                        (PrimitiveArrayLayouts.uByteArray(65)).readNative(addr + 261L),
                        (PrimitiveArrayLayouts.uByteArray(65)).readNative(addr + 326L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(66)).writeNative(addr, value.sysname)
                    (PrimitiveArrayLayouts.uByteArray(65)).writeNative(addr + 66L, value.nodename)
                    (PrimitiveArrayLayouts.uByteArray(65)).writeNative(addr + 131L, value.release)
                    (PrimitiveArrayLayouts.uByteArray(65)).writeNative(addr + 196L, value.version)
                    (PrimitiveArrayLayouts.uByteArray(65)).writeNative(addr + 261L, value.machine)
                    (PrimitiveArrayLayouts.uByteArray(65)).writeNative(addr + 326L, value.domainname)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utsname> = TYPE_LAYOUT
    }
}

public open class SiginfoT(
    public var siSigno: CInt,
    public var siCode: CInt,
    internal var siPid: PidT,
    internal var siUid: UidT,
    public var siErrno: CInt,
    public var pad: UIntArray,
) {
    public open fun clone(): SiginfoT = SiginfoT(siSigno, siCode, siPid, siUid, siErrno, pad)

    override fun toString(): String = "SiginfoT(siSigno=$siSigno, siCode=$siCode, siPid=$siPid, siUid=$siUid, siErrno=$siErrno, pad=$pad)"

    public open fun siAddr(): MutPtr {
        open class SiginfoSiAddr(
            public var siSigno: CInt,
            public var siCode: CInt,
            public var siPid: PidT,
            public var siUid: UidT,
            public var siErrno: CInt,
            public var siAddr: MutPtr,
        )
        fun localTypeLayoutL529C15(): StructTypeLayout<SiginfoSiAddr> {
            val structLayout =
                StructLayout.compute(
                    name = "SiginfoSiAddr",
                    fields =
                        listOf(
                            FieldSpec("siSigno", 4L, 4L),
                            FieldSpec("siCode", 4L, 4L),
                            FieldSpec("siPid", 4L, 4L),
                            FieldSpec("siUid", 4L, 4L),
                            FieldSpec("siErrno", 4L, 4L),
                            FieldSpec("siAddr", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                )
            return StructTypeLayout(
                structLayout,
                { addr ->
                    SiginfoSiAddr(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.siCode)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.siPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.siUid)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.siErrno)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.siAddr)
                },
            )
        }
        return (localTypeLayoutL529C15()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress).siAddr
    }

    public open fun siStatus(): CInt {
        open class SiginfoSigchld(
            public var siSigno: CInt,
            public var siCode: CInt,
            public var siPid: PidT,
            public var siUid: UidT,
            public var siErrno: CInt,
            public var siStatus: CInt,
        )
        fun localTypeLayoutL542C15(): StructTypeLayout<SiginfoSigchld> {
            val structLayout =
                StructLayout.compute(
                    name = "SiginfoSigchld",
                    fields =
                        listOf(
                            FieldSpec("siSigno", 4L, 4L),
                            FieldSpec("siCode", 4L, 4L),
                            FieldSpec("siPid", 4L, 4L),
                            FieldSpec("siUid", 4L, 4L),
                            FieldSpec("siErrno", 4L, 4L),
                            FieldSpec("siStatus", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                )
            return StructTypeLayout(
                structLayout,
                { addr ->
                    SiginfoSigchld(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.siCode)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.siPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.siUid)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.siErrno)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.siStatus)
                },
            )
        }
        return (localTypeLayoutL542C15()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress).siStatus
    }

    public open fun siPid(): PidT = this.siPid

    public open fun siUid(): UidT = this.siUid

    public open fun siValue(): Sigval {
        open class SiginfoSiValue(
            public var siSigno: CInt,
            public var siCode: CInt,
            public var siPid: PidT,
            public var siUid: UidT,
            public var siErrno: CInt,
            public var siValue: Sigval,
        )
        fun localTypeLayoutL563C15(): StructTypeLayout<SiginfoSiValue> {
            val structLayout =
                StructLayout.compute(
                    name = "SiginfoSiValue",
                    fields =
                        listOf(
                            FieldSpec("siSigno", 4L, 4L),
                            FieldSpec("siCode", 4L, 4L),
                            FieldSpec("siPid", 4L, 4L),
                            FieldSpec("siUid", 4L, 4L),
                            FieldSpec("siErrno", 4L, 4L),
                            FieldSpec("siValue", Sigval.typeLayout().sizeBytes, Sigval.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                )
            return StructTypeLayout(
                structLayout,
                { addr ->
                    SiginfoSiValue(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (Sigval.typeLayout()).readNative(addr + structLayout.offsetOf("siValue")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.siCode)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.siPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.siUid)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.siErrno)
                    (Sigval.typeLayout()).writeNative(addr + structLayout.offsetOf("siValue"), value.siValue)
                },
            )
        }
        return (localTypeLayoutL563C15()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress).siValue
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
                            FieldSpec("siPid", 4L, 4L),
                            FieldSpec("siUid", 4L, 4L),
                            FieldSpec("siErrno", 4L, 4L),
                            FieldSpec("pad", 128L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SiginfoT(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveArrayLayouts.uIntArray(32)).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.siCode)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.siPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.siUid)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.siErrno)
                    (PrimitiveArrayLayouts.uIntArray(32)).writeNative(addr + 20L, value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<SiginfoT> = TYPE_LAYOUT
    }
}

public open class Dirent(
    public var dVersion: kotlin.UInt,
    public var dIno: InoT,
    public var dType: CUchar,
    public var dUnused1: UByteArray,
    public var dInternal1: kotlin.UInt,
    public var dName: UByteArray,
) {
    public open fun clone(): Dirent = Dirent(dVersion, dIno, dType, dUnused1, dInternal1, dName)

    override fun toString(): String = "Dirent(dVersion=$dVersion, dIno=$dIno, dType=$dType, dUnused1=$dUnused1, dInternal1=$dInternal1, dName=$dName)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dirent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dirent",
                    fields =
                        listOf(
                            FieldSpec("dVersion", 4L, 4L),
                            FieldSpec("dIno", 8L, 8L),
                            FieldSpec("dType", 1L, 1L),
                            FieldSpec("dUnused1", 3L, 1L),
                            FieldSpec("dInternal1", 4L, 4L),
                            FieldSpec("dName", 256L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dirent(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U8).readNative(addr + 16L),
                        (PrimitiveArrayLayouts.uByteArray(3)).readNative(addr + 17L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveArrayLayouts.uByteArray(256)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.dVersion)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.dIno)
                    (PrimitiveLayouts.U8).writeNative(addr + 16L, value.dType)
                    (PrimitiveArrayLayouts.uByteArray(3)).writeNative(addr + 17L, value.dUnused1)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.dInternal1)
                    (PrimitiveArrayLayouts.uByteArray(256)).writeNative(addr + 24L, value.dName)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent> = TYPE_LAYOUT
    }
}

public open class MaxAlignT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<DoubleArray> = NativeHandleTypeLayout(),
) {
    public var priv: DoubleArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(priv: DoubleArray, fieldLayout: TypeLayout<DoubleArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(priv, AlignedTypeLayout(fieldLayout, 16L)), AlignedTypeLayout(fieldLayout, 16L))

    public fun pointerLayout(): TypeLayout<MaxAlignT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> MaxAlignT(ptr, layout) }, { it.priv })

    public open fun clone(): MaxAlignT = MaxAlignT(priv, fieldLayout)

    public companion object {
        public operator fun invoke(priv: DoubleArray, fieldLayout: TypeLayout<DoubleArray> = NativeHandleTypeLayout()): MaxAlignT = MaxAlignT(priv, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<DoubleArray> = NativeHandleTypeLayout()): MaxAlignT = MaxAlignT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<MaxAlignT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.doubleArray(4), 16L), { ptr, layout -> MaxAlignT(ptr, layout) }, { it.priv })
    }
}

public class CAnonymousIfrIfru internal constructor(
    public var ifruAddr: Sockaddr?,
    public var ifruBroadaddr: Sockaddr?,
    public var ifruDstaddr: Sockaddr?,
    public var ifruNetmask: Sockaddr?,
    public var ifruHwaddr: Sockaddr?,
    public var ifruFlags: CInt?,
    public var ifruMetric: CInt?,
    public var ifruMtu: CInt?,
    public var ifruIfindex: CInt?,
    ifruDataCtorArg: MutPtr?,
    public var ifruPad: UByteArray?,
) {
    public var ifruData: MutPtr? = ifruDataCtorArg
        internal set

    public constructor() : this(
        ifruAddr = null,
        ifruBroadaddr = null,
        ifruDstaddr = null,
        ifruNetmask = null,
        ifruHwaddr = null,
        ifruFlags = null,
        ifruMetric = null,
        ifruMtu = null,
        ifruIfindex = null,
        ifruDataCtorArg = null,
        ifruPad = null,
    )

    public fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__c_anonymous_ifr_ifru").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public companion object {
        public operator fun invoke(
            ifruAddr: Sockaddr? = null,
            ifruBroadaddr: Sockaddr? = null,
            ifruDstaddr: Sockaddr? = null,
            ifruNetmask: Sockaddr? = null,
            ifruHwaddr: Sockaddr? = null,
            ifruFlags: CInt? = null,
            ifruMetric: CInt? = null,
            ifruMtu: CInt? = null,
            ifruIfindex: CInt? = null,
            ifruData: MutPtr? = null,
            ifruPad: UByteArray? = null,
        ): CAnonymousIfrIfru =
            CAnonymousIfrIfru(
                ifruAddr = ifruAddr,
                ifruBroadaddr = ifruBroadaddr,
                ifruDstaddr = ifruDstaddr,
                ifruNetmask = ifruNetmask,
                ifruHwaddr = ifruHwaddr,
                ifruFlags = ifruFlags,
                ifruMetric = ifruMetric,
                ifruMtu = ifruMtu,
                ifruIfindex = ifruIfindex,
                ifruDataCtorArg = ifruData,
                ifruPad = ifruPad,
            )

        public fun typeLayout(): TypeLayout<CAnonymousIfrIfru> =
            object : TypeLayout<CAnonymousIfrIfru> {
                override val alignBytes: Long = listOf((Sockaddr.typeLayout()).alignBytes, (Sockaddr.typeLayout()).alignBytes, (Sockaddr.typeLayout()).alignBytes, (Sockaddr.typeLayout()).alignBytes, (Sockaddr.typeLayout()).alignBytes, (PrimitiveLayouts.I32).alignBytes, (PrimitiveLayouts.I32).alignBytes, (PrimitiveLayouts.I32).alignBytes, (PrimitiveLayouts.I32).alignBytes, (PrimitiveLayouts.mutPtrLayout(64)).alignBytes, (PrimitiveArrayLayouts.uByteArray(28)).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((Sockaddr.typeLayout()).sizeBytes, (Sockaddr.typeLayout()).sizeBytes, (Sockaddr.typeLayout()).sizeBytes, (Sockaddr.typeLayout()).sizeBytes, (Sockaddr.typeLayout()).sizeBytes, (PrimitiveLayouts.I32).sizeBytes, (PrimitiveLayouts.I32).sizeBytes, (PrimitiveLayouts.I32).sizeBytes, (PrimitiveLayouts.I32).sizeBytes, (PrimitiveLayouts.mutPtrLayout(64)).sizeBytes, (PrimitiveArrayLayouts.uByteArray(28)).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousIfrIfru =
                    CAnonymousIfrIfru((Sockaddr.typeLayout()).readNative(addr), (Sockaddr.typeLayout()).readNative(addr), (Sockaddr.typeLayout()).readNative(addr), (Sockaddr.typeLayout()).readNative(addr), (Sockaddr.typeLayout()).readNative(addr), (PrimitiveLayouts.I32).readNative(addr), (PrimitiveLayouts.I32).readNative(addr), (PrimitiveLayouts.I32).readNative(addr), (PrimitiveLayouts.I32).readNative(addr), (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr), (PrimitiveArrayLayouts.uByteArray(28)).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousIfrIfru) {
                    value.ifruAddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruBroadaddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruDstaddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruNetmask?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruHwaddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruFlags?.let { (PrimitiveLayouts.I32).writeNative(addr, it) }
                    value.ifruMetric?.let { (PrimitiveLayouts.I32).writeNative(addr, it) }
                    value.ifruMtu?.let { (PrimitiveLayouts.I32).writeNative(addr, it) }
                    value.ifruIfindex?.let { (PrimitiveLayouts.I32).writeNative(addr, it) }
                    value.ifruData?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                    value.ifruPad?.let { (PrimitiveArrayLayouts.uByteArray(28)).writeNative(addr, it) }
                }
            }
    }
}

public open class Ifreq(
    /**
     * if name, e.g. "en0"
     */
    public var ifrName: UByteArray,
    public var ifrIfru: CAnonymousIfrIfru,
) {
    public open fun clone(): Ifreq = Ifreq(ifrName, ifrIfru)

    override fun toString(): String = "Ifreq(ifrName=$ifrName, ifrIfru=$ifrIfru)"

    public companion object
}

public class CAnonymousIfcIfcu internal constructor(
    ifcuBufCtorArg: CaddrT?,
    ifcuReqCtorArg: MutPtr?,
) {
    public var ifcuBuf: CaddrT? = ifcuBufCtorArg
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

    public companion object {
        public operator fun invoke(
            ifcuBuf: CaddrT? = null,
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

public open class Ifconf(
    public var ifcLen: CInt,
    public var ifcIfcu: CAnonymousIfcIfcu,
) {
    public open fun clone(): Ifconf = Ifconf(ifcLen, ifcIfcu)

    override fun toString(): String = "Ifconf(ifcLen=$ifcLen, ifcIfcu=$ifcIfcu)"

    public companion object
}

public open class Utmpx(
    public var utType: CShort,
    public var utPid: PidT,
    public var utLine: UByteArray,
    public var utId: UByteArray,
    public var utTime: TimeT,
    public var utUser: UByteArray,
    public var utHost: UByteArray,
    public var utAddr: CLong,
    public var utTv: Timeval,
) {
    public open fun clone(): Utmpx = Utmpx(utType, utPid, utLine, utId, utTime, utUser, utHost, utAddr, utTv)

    override fun toString(): String = "Utmpx(utType=$utType, utPid=$utPid, utLine=$utLine, utId=$utId, utTime=$utTime, utUser=$utUser, utHost=$utHost, utAddr=$utAddr, utTv=$utTv)"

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
                            FieldSpec("utId", ((UT_IDLEN).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("utTime", 8L, 8L),
                            FieldSpec("utUser", ((UT_NAMESIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("utHost", ((UT_HOSTSIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("utAddr", 8L, 8L),
                            FieldSpec("utTv", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utmpx(
                        (PrimitiveLayouts.I16).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uByteArray(UT_LINESIZE)).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uByteArray(UT_IDLEN)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utId")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTime")),
                        (PrimitiveArrayLayouts.uByteArray(UT_NAMESIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utUser")),
                        (PrimitiveArrayLayouts.uByteArray(UT_HOSTSIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utAddr")),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I16).writeNative(addr, value.utType)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.utPid)
                    (PrimitiveArrayLayouts.uByteArray(UT_LINESIZE)).writeNative(addr + 8L, value.utLine)
                    (PrimitiveArrayLayouts.uByteArray(UT_IDLEN)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utId"), value.utId)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTime"), value.utTime)
                    (PrimitiveArrayLayouts.uByteArray(UT_NAMESIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utUser"), value.utUser)
                    (PrimitiveArrayLayouts.uByteArray(UT_HOSTSIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost"), value.utHost)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utAddr"), value.utAddr)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv"), value.utTv)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utmpx> = TYPE_LAYOUT
    }
}
