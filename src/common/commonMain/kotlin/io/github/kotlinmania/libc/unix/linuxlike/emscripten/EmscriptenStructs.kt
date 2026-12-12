@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.emscripten

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.CcT
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SighandlerT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.KeyT
import io.github.kotlinmania.libc.unix.linuxlike.SpeedT
import io.github.kotlinmania.libc.unix.linuxlike.TcflagT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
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
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public fun interface FnCallback {
    public operator fun invoke()
}

public open class GlobT internal constructor(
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

    public open fun clone(): GlobT = GlobT(glPathc, glPathv, glOffs, glFlags, unused1, unused2, unused3, unused4, unused5)

    override fun toString(): String = "GlobT(glPathc=$glPathc, glPathv=$glPathv, glOffs=$glOffs, glFlags=$glFlags, unused1=$unused1, unused2=$unused2, unused3=$unused3, unused4=$unused4, unused5=$unused5)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<GlobT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "GlobT",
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
                    GlobT(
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

        public fun typeLayout(): StructTypeLayout<GlobT> = TYPE_LAYOUT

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
        ): GlobT =
            GlobT(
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

public open class Passwd internal constructor(
    pwNameCtorArg: MutPtr,
    pwPasswdCtorArg: MutPtr,
    public var pwUid: UidT,
    public var pwGid: GidT,
    pwGecosCtorArg: MutPtr,
    pwDirCtorArg: MutPtr,
    pwShellCtorArg: MutPtr,
) {
    public var pwName: MutPtr = pwNameCtorArg
        internal set

    public var pwPasswd: MutPtr = pwPasswdCtorArg
        internal set

    public var pwGecos: MutPtr = pwGecosCtorArg
        internal set

    public var pwDir: MutPtr = pwDirCtorArg
        internal set

    public var pwShell: MutPtr = pwShellCtorArg
        internal set

    public open fun clone(): Passwd = Passwd(pwName, pwPasswd, pwUid, pwGid, pwGecos, pwDir, pwShell)

    override fun toString(): String = "Passwd(pwName=$pwName, pwPasswd=$pwPasswd, pwUid=$pwUid, pwGid=$pwGid, pwGecos=$pwGecos, pwDir=$pwDir, pwShell=$pwShell)"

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
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.pwName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.pwPasswd)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.pwUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.pwGid)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.pwGecos)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.pwDir)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.pwShell)
                },
            )

        public fun typeLayout(): StructTypeLayout<Passwd> = TYPE_LAYOUT

        public operator fun invoke(
            pwName: MutPtr,
            pwPasswd: MutPtr,
            pwUid: UidT,
            pwGid: GidT,
            pwGecos: MutPtr,
            pwDir: MutPtr,
            pwShell: MutPtr,
        ): Passwd =
            Passwd(
                pwNameCtorArg = pwName,
                pwPasswdCtorArg = pwPasswd,
                pwUid = pwUid,
                pwGid = pwGid,
                pwGecosCtorArg = pwGecos,
                pwDirCtorArg = pwDir,
                pwShellCtorArg = pwShell,
            )
    }
}

public open class Spwd internal constructor(
    spNampCtorArg: MutPtr,
    spPwdpCtorArg: MutPtr,
    public var spLstchg: CLong,
    public var spMin: CLong,
    public var spMax: CLong,
    public var spWarn: CLong,
    public var spInact: CLong,
    public var spExpire: CLong,
    public var spFlag: CUlong,
) {
    public var spNamp: MutPtr = spNampCtorArg
        internal set

    public var spPwdp: MutPtr = spPwdpCtorArg
        internal set

    public open fun clone(): Spwd = Spwd(spNamp, spPwdp, spLstchg, spMin, spMax, spWarn, spInact, spExpire, spFlag)

    override fun toString(): String = "Spwd(spNamp=$spNamp, spPwdp=$spPwdp, spLstchg=$spLstchg, spMin=$spMin, spMax=$spMax, spWarn=$spWarn, spInact=$spInact, spExpire=$spExpire, spFlag=$spFlag)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Spwd> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Spwd",
                    fields =
                        listOf(
                            FieldSpec("spNamp", 8L, 8L),
                            FieldSpec("spPwdp", 8L, 8L),
                            FieldSpec("spLstchg", 8L, 8L),
                            FieldSpec("spMin", 8L, 8L),
                            FieldSpec("spMax", 8L, 8L),
                            FieldSpec("spWarn", 8L, 8L),
                            FieldSpec("spInact", 8L, 8L),
                            FieldSpec("spExpire", 8L, 8L),
                            FieldSpec("spFlag", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Spwd(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.spNamp)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.spPwdp)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.spLstchg)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.spMin)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.spMax)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.spWarn)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.spInact)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.spExpire)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.spFlag)
                },
            )

        public fun typeLayout(): StructTypeLayout<Spwd> = TYPE_LAYOUT

        public operator fun invoke(
            spNamp: MutPtr,
            spPwdp: MutPtr,
            spLstchg: CLong,
            spMin: CLong,
            spMax: CLong,
            spWarn: CLong,
            spInact: CLong,
            spExpire: CLong,
            spFlag: CUlong,
        ): Spwd =
            Spwd(
                spNampCtorArg = spNamp,
                spPwdpCtorArg = spPwdp,
                spLstchg = spLstchg,
                spMin = spMin,
                spMax = spMax,
                spWarn = spWarn,
                spInact = spInact,
                spExpire = spExpire,
                spFlag = spFlag,
            )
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
    public var fUnused: CInt,
    public var fFlag: CUlong,
    public var fNamemax: CUlong,
    public var fSpare: IntArray,
) {
    public open fun clone(): Statvfs = Statvfs(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fUnused, fFlag, fNamemax, fSpare)

    override fun toString(): String = "Statvfs(fBsize=$fBsize, fFrsize=$fFrsize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFavail=$fFavail, fFsid=$fFsid, fUnused=$fUnused, fFlag=$fFlag, fNamemax=$fNamemax, fSpare=$fSpare)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statvfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statvfs",
                    fields =
                        listOf(
                            FieldSpec("fBsize", 8L, 8L),
                            FieldSpec("fFrsize", 8L, 8L),
                            FieldSpec("fBlocks", 4L, 4L),
                            FieldSpec("fBfree", 4L, 4L),
                            FieldSpec("fBavail", 4L, 4L),
                            FieldSpec("fFiles", 4L, 4L),
                            FieldSpec("fFfree", 4L, 4L),
                            FieldSpec("fFavail", 4L, 4L),
                            FieldSpec("fFsid", 8L, 8L),
                            FieldSpec("fUnused", 4L, 4L),
                            FieldSpec("fFlag", 8L, 8L),
                            FieldSpec("fNamemax", 8L, 8L),
                            FieldSpec("fSpare", 24L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statvfs(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.I32).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveArrayLayouts.intArray(6)).readNative(addr + 72L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.fBsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.fFrsize)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.fBlocks)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.fBfree)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.fBavail)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.fFiles)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.fFfree)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.fFavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.fFsid)
                    (PrimitiveLayouts.I32).writeNative(addr + 48L, value.fUnused)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.fFlag)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.fNamemax)
                    (PrimitiveArrayLayouts.intArray(6)).writeNative(addr + 72L, value.fSpare)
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
    public var ssiPtr: ULong,
    public var ssiUtime: ULong,
    public var ssiStime: ULong,
    public var ssiAddr: ULong,
    public var ssiAddrLsb: UShort,
    public var pad2: UShort,
    public var ssiSyscall: Int,
    public var ssiCallAddr: ULong,
    public var ssiArch: UInt,
    public var pad: UByteArray,
) {
    public open fun clone(): SignalfdSiginfo = SignalfdSiginfo(ssiSigno, ssiErrno, ssiCode, ssiPid, ssiUid, ssiFd, ssiTid, ssiBand, ssiOverrun, ssiTrapno, ssiStatus, ssiInt, ssiPtr, ssiUtime, ssiStime, ssiAddr, ssiAddrLsb, pad2, ssiSyscall, ssiCallAddr, ssiArch, pad)

    override fun toString(): String = "SignalfdSiginfo(ssiSigno=$ssiSigno, ssiErrno=$ssiErrno, ssiCode=$ssiCode, ssiPid=$ssiPid, ssiUid=$ssiUid, ssiFd=$ssiFd, ssiTid=$ssiTid, ssiBand=$ssiBand, ssiOverrun=$ssiOverrun, ssiTrapno=$ssiTrapno, ssiStatus=$ssiStatus, ssiInt=$ssiInt, ssiPtr=$ssiPtr, ssiUtime=$ssiUtime, ssiStime=$ssiStime, ssiAddr=$ssiAddr, ssiAddrLsb=$ssiAddrLsb, pad2=$pad2, ssiSyscall=$ssiSyscall, ssiCallAddr=$ssiCallAddr, ssiArch=$ssiArch, pad=$pad)"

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
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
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
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.ssiPtr)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.ssiUtime)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.ssiStime)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.ssiAddr)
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

public open class FsidT(
    public var value: IntArray,
) {
    public open fun clone(): FsidT = FsidT(value)

    override fun toString(): String = "FsidT(value=$value)"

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
                        (PrimitiveArrayLayouts.intArray(2)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.intArray(2)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<FsidT> = TYPE_LAYOUT
    }
}

public open class CpuSetT(
    public var bits: UIntArray,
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
                            FieldSpec("bits", 128L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CpuSetT(
                        (PrimitiveArrayLayouts.uIntArray(32)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(32)).writeNative(addr, value.bits)
                },
            )

        public fun typeLayout(): StructTypeLayout<CpuSetT> = TYPE_LAYOUT
    }
}

// System V IPC
public open class Msginfo(
    public var msgpool: CInt,
    public var msgmap: CInt,
    public var msgmax: CInt,
    public var msgmnb: CInt,
    public var msgmni: CInt,
    public var msgssz: CInt,
    public var msgtql: CInt,
    public var msgseg: CUshort,
) {
    public open fun clone(): Msginfo = Msginfo(msgpool, msgmap, msgmax, msgmnb, msgmni, msgssz, msgtql, msgseg)

    override fun toString(): String = "Msginfo(msgpool=$msgpool, msgmap=$msgmap, msgmax=$msgmax, msgmnb=$msgmnb, msgmni=$msgmni, msgssz=$msgssz, msgtql=$msgtql, msgseg=$msgseg)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Msginfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Msginfo",
                    fields =
                        listOf(
                            FieldSpec("msgpool", 4L, 4L),
                            FieldSpec("msgmap", 4L, 4L),
                            FieldSpec("msgmax", 4L, 4L),
                            FieldSpec("msgmnb", 4L, 4L),
                            FieldSpec("msgmni", 4L, 4L),
                            FieldSpec("msgssz", 4L, 4L),
                            FieldSpec("msgtql", 4L, 4L),
                            FieldSpec("msgseg", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Msginfo(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.U16).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.msgpool)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.msgmap)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.msgmax)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.msgmnb)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.msgmni)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.msgssz)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.msgtql)
                    (PrimitiveLayouts.U16).writeNative(addr + 28L, value.msgseg)
                },
            )

        public fun typeLayout(): StructTypeLayout<Msginfo> = TYPE_LAYOUT
    }
}

public open class Sembuf(
    public var semNum: CUshort,
    public var semOp: CShort,
    public var semFlg: CShort,
) {
    public open fun clone(): Sembuf = Sembuf(semNum, semOp, semFlg)

    override fun toString(): String = "Sembuf(semNum=$semNum, semOp=$semOp, semFlg=$semFlg)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sembuf> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sembuf",
                    fields =
                        listOf(
                            FieldSpec("semNum", 2L, 2L),
                            FieldSpec("semOp", 2L, 2L),
                            FieldSpec("semFlg", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sembuf(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 2L),
                        (PrimitiveLayouts.I16).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.semNum)
                    (PrimitiveLayouts.I16).writeNative(addr + 2L, value.semOp)
                    (PrimitiveLayouts.I16).writeNative(addr + 4L, value.semFlg)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sembuf> = TYPE_LAYOUT
    }
}

public open class Sigaction(
    public var saSigaction: SighandlerT,
    public var saMask: SigsetT,
    public var saFlags: CInt,
    public var saRestorer: CFnPtr?,
) {
    public open fun clone(): Sigaction = Sigaction(saSigaction, saMask, saFlags, saRestorer)

    override fun toString(): String = "Sigaction(saSigaction=$saSigaction, saMask=$saMask, saFlags=$saFlags, saRestorer=$saRestorer)"

    public companion object
}

public open class IpcPerm(
    public var ipcPermKey: KeyT,
    public var uid: UidT,
    public var gid: GidT,
    public var cuid: UidT,
    public var cgid: GidT,
    public var mode: ModeT,
    public var seq: CInt,
    public var unused1: CLong,
    public var unused2: CLong,
) {
    public open fun clone(): IpcPerm = IpcPerm(ipcPermKey, uid, gid, cuid, cgid, mode, seq, unused1, unused2)

    override fun toString(): String = "IpcPerm(ipcPermKey=$ipcPermKey, uid=$uid, gid=$gid, cuid=$cuid, cgid=$cgid, mode=$mode, seq=$seq, unused1=$unused1, unused2=$unused2)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IpcPerm> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IpcPerm",
                    fields =
                        listOf(
                            FieldSpec("ipcPermKey", 4L, 4L),
                            FieldSpec("uid", 4L, 4L),
                            FieldSpec("gid", 4L, 4L),
                            FieldSpec("cuid", 4L, 4L),
                            FieldSpec("cgid", 4L, 4L),
                            FieldSpec("mode", 4L, 4L),
                            FieldSpec("seq", 4L, 4L),
                            FieldSpec("unused1", 8L, 8L),
                            FieldSpec("unused2", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IpcPerm(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.ipcPermKey)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.uid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.gid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.cuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.cgid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.mode)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.seq)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.unused1)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.unused2)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpcPerm> = TYPE_LAYOUT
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

public open class PthreadAttrT(
    public var size: UIntArray,
) {
    public open fun clone(): PthreadAttrT = PthreadAttrT(size)

    override fun toString(): String = "PthreadAttrT(size=$size)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadAttrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadAttrT",
                    fields =
                        listOf(
                            FieldSpec("size", 44L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadAttrT(
                        (PrimitiveArrayLayouts.uIntArray(11)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(11)).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadAttrT> = TYPE_LAYOUT
    }
}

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
                            FieldSpec("value", 256L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SigsetT(
                        (PrimitiveArrayLayouts.uLongArray(32)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(32)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<SigsetT> = TYPE_LAYOUT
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
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.I32).readNative(addr + 44L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.msgName)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.msgNamelen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.msgIov)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.msgIovlen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.msgControl)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.msgControllen)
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
    public var cmsgLen: SocklenT,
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
                            FieldSpec("cmsgLen", 4L, 4L),
                            FieldSpec("cmsgLevel", 4L, 4L),
                            FieldSpec("cmsgType", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Cmsghdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cmsgLen)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.cmsgLevel)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.cmsgType)
                },
            )

        public fun typeLayout(): StructTypeLayout<Cmsghdr> = TYPE_LAYOUT
    }
}

public open class SemT(
    public var value: IntArray,
) {
    public open fun clone(): SemT = SemT(value)

    override fun toString(): String = "SemT(value=$value)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SemT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SemT",
                    fields =
                        listOf(
                            FieldSpec("value", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SemT(
                        (PrimitiveArrayLayouts.intArray(4)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.intArray(4)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<SemT> = TYPE_LAYOUT
    }
}

public open class Stat(
    public var stDev: DevT,
    public var stDevPadding: CInt,
    public var stInoTruncated: CLong,
    public var stMode: ModeT,
    public var stNlink: NlinkT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stRdev: DevT,
    public var stRdevPadding: CInt,
    public var stSize: OffT,
    public var stBlksize: BlksizeT,
    public var stBlocks: BlkcntT,
    public var stAtime: TimeT,
    public var stAtimeNsec: CLong,
    public var stMtime: TimeT,
    public var stMtimeNsec: CLong,
    public var stCtime: TimeT,
    public var stCtimeNsec: CLong,
    public var stIno: InoT,
) {
    public open fun clone(): Stat = Stat(stDev, stDevPadding, stInoTruncated, stMode, stNlink, stUid, stGid, stRdev, stRdevPadding, stSize, stBlksize, stBlocks, stAtime, stAtimeNsec, stMtime, stMtimeNsec, stCtime, stCtimeNsec, stIno)

    override fun toString(): String = "Stat(stDev=$stDev, stDevPadding=$stDevPadding, stInoTruncated=$stInoTruncated, stMode=$stMode, stNlink=$stNlink, stUid=$stUid, stGid=$stGid, stRdev=$stRdev, stRdevPadding=$stRdevPadding, stSize=$stSize, stBlksize=$stBlksize, stBlocks=$stBlocks, stAtime=$stAtime, stAtimeNsec=$stAtimeNsec, stMtime=$stMtime, stMtimeNsec=$stMtimeNsec, stCtime=$stCtime, stCtimeNsec=$stCtimeNsec, stIno=$stIno)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stDev", 4L, 4L),
                            FieldSpec("stDevPadding", 4L, 4L),
                            FieldSpec("stInoTruncated", 8L, 8L),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stNlink", 4L, 4L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", 4L, 4L),
                            FieldSpec("stRdevPadding", 4L, 4L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stBlksize", 8L, 8L),
                            FieldSpec("stBlocks", 4L, 4L),
                            FieldSpec("stAtime", 8L, 8L),
                            FieldSpec("stAtimeNsec", 8L, 8L),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", 8L, 8L),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", 8L, 8L),
                            FieldSpec("stIno", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.I32).readNative(addr + 36L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I32).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.I64).readNative(addr + 88L),
                        (PrimitiveLayouts.I64).readNative(addr + 96L),
                        (PrimitiveLayouts.I64).readNative(addr + 104L),
                        (PrimitiveLayouts.U64).readNative(addr + 112L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.stDevPadding)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.stInoTruncated)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.stMode)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.stGid)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.stRdev)
                    (PrimitiveLayouts.I32).writeNative(addr + 36L, value.stRdevPadding)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.stSize)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.stBlksize)
                    (PrimitiveLayouts.I32).writeNative(addr + 56L, value.stBlocks)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.stAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.stAtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.stMtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 88L, value.stMtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + 96L, value.stCtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 104L, value.stCtimeNsec)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.stIno)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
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

public open class ShmidDs(
    public var shmPerm: IpcPerm,
    public var shmSegsz: SizeT,
    public var shmAtime: TimeT,
    public var shmDtime: TimeT,
    public var shmCtime: TimeT,
    public var shmCpid: PidT,
    public var shmLpid: PidT,
    public var shmNattch: CUlong,
    public var pad1: CUlong,
    public var pad2: CUlong,
) {
    public open fun clone(): ShmidDs = ShmidDs(shmPerm, shmSegsz, shmAtime, shmDtime, shmCtime, shmCpid, shmLpid, shmNattch, pad1, pad2)

    override fun toString(): String = "ShmidDs(shmPerm=$shmPerm, shmSegsz=$shmSegsz, shmAtime=$shmAtime, shmDtime=$shmDtime, shmCtime=$shmCtime, shmCpid=$shmCpid, shmLpid=$shmLpid, shmNattch=$shmNattch, pad1=$pad1, pad2=$pad2)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmidDs",
                    fields =
                        listOf(
                            FieldSpec("shmPerm", 48L, 8L),
                            FieldSpec("shmSegsz", 8L, 8L),
                            FieldSpec("shmAtime", 8L, 8L),
                            FieldSpec("shmDtime", 8L, 8L),
                            FieldSpec("shmCtime", 8L, 8L),
                            FieldSpec("shmCpid", 4L, 4L),
                            FieldSpec("shmLpid", 4L, 4L),
                            FieldSpec("shmNattch", 8L, 8L),
                            FieldSpec("pad1", 8L, 8L),
                            FieldSpec("pad2", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ShmidDs(
                        (IpcPerm.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.I32).readNative(addr + 80L),
                        (PrimitiveLayouts.I32).readNative(addr + 84L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveLayouts.U64).readNative(addr + 104L),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr, value.shmPerm)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.shmSegsz)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.shmAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.shmDtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.shmCtime)
                    (PrimitiveLayouts.I32).writeNative(addr + 80L, value.shmCpid)
                    (PrimitiveLayouts.I32).writeNative(addr + 84L, value.shmLpid)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.shmNattch)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.pad1)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.pad2)
                },
            )

        public fun typeLayout(): StructTypeLayout<ShmidDs> = TYPE_LAYOUT
    }
}

public open class MsqidDs(
    public var msgPerm: IpcPerm,
    public var msgStime: TimeT,
    public var msgRtime: TimeT,
    public var msgCtime: TimeT,
    public var msgCbytes: CUlong,
    public var msgQnum: MsgqnumT,
    public var msgQbytes: MsglenT,
    public var msgLspid: PidT,
    public var msgLrpid: PidT,
    public var pad1: CUlong,
    public var pad2: CUlong,
) {
    public open fun clone(): MsqidDs = MsqidDs(msgPerm, msgStime, msgRtime, msgCtime, msgCbytes, msgQnum, msgQbytes, msgLspid, msgLrpid, pad1, pad2)

    override fun toString(): String = "MsqidDs(msgPerm=$msgPerm, msgStime=$msgStime, msgRtime=$msgRtime, msgCtime=$msgCtime, msgCbytes=$msgCbytes, msgQnum=$msgQnum, msgQbytes=$msgQbytes, msgLspid=$msgLspid, msgLrpid=$msgLrpid, pad1=$pad1, pad2=$pad2)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MsqidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MsqidDs",
                    fields =
                        listOf(
                            FieldSpec("msgPerm", 48L, 8L),
                            FieldSpec("msgStime", 8L, 8L),
                            FieldSpec("msgRtime", 8L, 8L),
                            FieldSpec("msgCtime", 8L, 8L),
                            FieldSpec("msgCbytes", 8L, 8L),
                            FieldSpec("msgQnum", 8L, 8L),
                            FieldSpec("msgQbytes", 8L, 8L),
                            FieldSpec("msgLspid", 4L, 4L),
                            FieldSpec("msgLrpid", 4L, 4L),
                            FieldSpec("pad1", 8L, 8L),
                            FieldSpec("pad2", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MsqidDs(
                        (IpcPerm.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.I32).readNative(addr + 96L),
                        (PrimitiveLayouts.I32).readNative(addr + 100L),
                        (PrimitiveLayouts.U64).readNative(addr + 104L),
                        (PrimitiveLayouts.U64).readNative(addr + 112L),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr, value.msgPerm)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.msgStime)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.msgRtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.msgCtime)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.msgCbytes)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.msgQnum)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.msgQbytes)
                    (PrimitiveLayouts.I32).writeNative(addr + 96L, value.msgLspid)
                    (PrimitiveLayouts.I32).writeNative(addr + 100L, value.msgLrpid)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.pad1)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.pad2)
                },
            )

        public fun typeLayout(): StructTypeLayout<MsqidDs> = TYPE_LAYOUT
    }
}

public open class Statfs(
    public var fType: CUlong,
    public var fBsize: CUlong,
    public var fBlocks: FsblkcntT,
    public var fBfree: FsblkcntT,
    public var fBavail: FsblkcntT,
    public var fFiles: FsfilcntT,
    public var fFfree: FsfilcntT,
    public var fFsid: FsidT,
    public var fNamelen: CUlong,
    public var fFrsize: CUlong,
    public var fFlags: CUlong,
    public var fSpare: ULongArray,
) {
    public open fun clone(): Statfs = Statfs(fType, fBsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid, fNamelen, fFrsize, fFlags, fSpare)

    override fun toString(): String = "Statfs(fType=$fType, fBsize=$fBsize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFsid=$fFsid, fNamelen=$fNamelen, fFrsize=$fFrsize, fFlags=$fFlags, fSpare=$fSpare)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs",
                    fields =
                        listOf(
                            FieldSpec("fType", 8L, 8L),
                            FieldSpec("fBsize", 8L, 8L),
                            FieldSpec("fBlocks", 4L, 4L),
                            FieldSpec("fBfree", 4L, 4L),
                            FieldSpec("fBavail", 4L, 4L),
                            FieldSpec("fFiles", 4L, 4L),
                            FieldSpec("fFfree", 4L, 4L),
                            FieldSpec("fFsid", 8L, 4L),
                            FieldSpec("fNamelen", 8L, 8L),
                            FieldSpec("fFrsize", 8L, 8L),
                            FieldSpec("fFlags", 8L, 8L),
                            FieldSpec("fSpare", 32L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (FsidT.typeLayout()).readNative(addr + 36L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveArrayLayouts.uLongArray(4)).readNative(addr + 72L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.fType)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.fBsize)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.fBlocks)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.fBfree)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.fBavail)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.fFiles)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.fFfree)
                    (FsidT.typeLayout()).writeNative(addr + 36L, value.fFsid)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.fNamelen)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.fFrsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.fFlags)
                    (PrimitiveArrayLayouts.uLongArray(4)).writeNative(addr + 72L, value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statfs> = TYPE_LAYOUT
    }
}

public open class SiginfoT(
    public var siSigno: CInt,
    public var siErrno: CInt,
    public var siCode: CInt,
    public var pad: IntArray,
    public var align: IntArray,
) {
    public open fun clone(): SiginfoT = SiginfoT(siSigno, siErrno, siCode, pad, align)

    override fun toString(): String = "SiginfoT(siSigno=$siSigno, siErrno=$siErrno, siCode=$siCode, pad=$pad, align=$align)"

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
                            FieldSpec("align", 0L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SiginfoT(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.intArray(29)).readNative(addr + 12L),
                        (PrimitiveArrayLayouts.intArray(0)).readNative(addr + 128L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.siErrno)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.siCode)
                    (PrimitiveArrayLayouts.intArray(29)).writeNative(addr + 12L, value.pad)
                    (PrimitiveArrayLayouts.intArray(0)).writeNative(addr + 128L, value.align)
                },
            )

        public fun typeLayout(): StructTypeLayout<SiginfoT> = TYPE_LAYOUT
    }
}

public open class ArpdRequest(
    public var req: CUshort,
    public var ip: UInt,
    public var dev: CUlong,
    public var stamp: CUlong,
    public var updated: CUlong,
    public var ha: UByteArray,
) {
    public open fun clone(): ArpdRequest = ArpdRequest(req, ip, dev, stamp, updated, ha)

    override fun toString(): String = "ArpdRequest(req=$req, ip=$ip, dev=$dev, stamp=$stamp, updated=$updated, ha=$ha)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ArpdRequest> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ArpdRequest",
                    fields =
                        listOf(
                            FieldSpec("req", 2L, 2L),
                            FieldSpec("ip", 4L, 4L),
                            FieldSpec("dev", 8L, 8L),
                            FieldSpec("stamp", 8L, 8L),
                            FieldSpec("updated", 8L, 8L),
                            FieldSpec("ha", ((MAX_ADDR_LEN).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ArpdRequest(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveArrayLayouts.uByteArray(MAX_ADDR_LEN)).readNative(addr + 32L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.req)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.ip)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.dev)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.stamp)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.updated)
                    (PrimitiveArrayLayouts.uByteArray(MAX_ADDR_LEN)).writeNative(addr + 32L, value.ha)
                },
            )

        public fun typeLayout(): StructTypeLayout<ArpdRequest> = TYPE_LAYOUT
    }
}

public open class PthreadMutexT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout(),
) {
    public var size: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(size: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(size, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadMutexT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadMutexT(ptr, layout) }, { it.size })

    public open fun clone(): PthreadMutexT = PthreadMutexT(size, fieldLayout)

    public companion object {
        public operator fun invoke(size: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadMutexT = PthreadMutexT(size, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadMutexT = PthreadMutexT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadMutexT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_MUTEX_T), 4L), { ptr, layout -> PthreadMutexT(ptr, layout) }, { it.size })
    }
}

public open class PthreadRwlockT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout(),
) {
    public var size: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(size: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(size, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadRwlockT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadRwlockT(ptr, layout) }, { it.size })

    public open fun clone(): PthreadRwlockT = PthreadRwlockT(size, fieldLayout)

    public companion object {
        public operator fun invoke(size: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadRwlockT = PthreadRwlockT(size, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadRwlockT = PthreadRwlockT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadRwlockT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_RWLOCK_T), 4L), { ptr, layout -> PthreadRwlockT(ptr, layout) }, { it.size })
    }
}

public open class PthreadMutexattrT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout(),
) {
    public var size: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(size: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(size, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadMutexattrT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadMutexattrT(ptr, layout) }, { it.size })

    public open fun clone(): PthreadMutexattrT = PthreadMutexattrT(size, fieldLayout)

    public companion object {
        public operator fun invoke(size: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadMutexattrT = PthreadMutexattrT(size, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadMutexattrT = PthreadMutexattrT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadMutexattrT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_MUTEXATTR_T), 4L), { ptr, layout -> PthreadMutexattrT(ptr, layout) }, { it.size })
    }
}

public open class PthreadRwlockattrT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout(),
) {
    public var size: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(size: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(size, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadRwlockattrT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadRwlockattrT(ptr, layout) }, { it.size })

    public open fun clone(): PthreadRwlockattrT = PthreadRwlockattrT(size, fieldLayout)

    public companion object {
        public operator fun invoke(size: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadRwlockattrT = PthreadRwlockattrT(size, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadRwlockattrT = PthreadRwlockattrT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadRwlockattrT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_RWLOCKATTR_T), 4L), { ptr, layout -> PthreadRwlockattrT(ptr, layout) }, { it.size })
    }
}

public open class PthreadCondattrT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout(),
) {
    public var size: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(size: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(size, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadCondattrT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadCondattrT(ptr, layout) }, { it.size })

    public open fun clone(): PthreadCondattrT = PthreadCondattrT(size, fieldLayout)

    public companion object {
        public operator fun invoke(size: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadCondattrT = PthreadCondattrT(size, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadCondattrT = PthreadCondattrT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadCondattrT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_CONDATTR_T), 4L), { ptr, layout -> PthreadCondattrT(ptr, layout) }, { it.size })
    }
}

public open class Dirent(
    public var dIno: InoT,
    public var dOff: OffT,
    public var dReclen: CUshort,
    public var dType: CUchar,
    public var dName: UByteArray,
) {
    public open fun clone(): Dirent = Dirent(dIno, dOff, dReclen, dType, dName)

    override fun toString(): String = "Dirent(dIno=$dIno, dOff=$dOff, dReclen=$dReclen, dType=$dType, dName=$dName)"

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
                        (PrimitiveLayouts.U16).readNative(addr + 16L),
                        (PrimitiveLayouts.U8).readNative(addr + 18L),
                        (PrimitiveArrayLayouts.uByteArray(256)).readNative(addr + 19L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dIno)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.dOff)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.dReclen)
                    (PrimitiveLayouts.U8).writeNative(addr + 18L, value.dType)
                    (PrimitiveArrayLayouts.uByteArray(256)).writeNative(addr + 19L, value.dName)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent> = TYPE_LAYOUT
    }
}

public open class Sysinfo(
    public var uptime: CUlong,
    public var loads: ULongArray,
    public var totalram: CUlong,
    public var freeram: CUlong,
    public var sharedram: CUlong,
    public var bufferram: CUlong,
    public var totalswap: CUlong,
    public var freeswap: CUlong,
    public var procs: CUshort,
    public var pad: CUshort,
    public var totalhigh: CUlong,
    public var freehigh: CUlong,
    public var memUnit: CUint,
    public var reserved: UByteArray,
) {
    public open fun clone(): Sysinfo = Sysinfo(uptime, loads, totalram, freeram, sharedram, bufferram, totalswap, freeswap, procs, pad, totalhigh, freehigh, memUnit, reserved)

    override fun toString(): String = "Sysinfo(uptime=$uptime, loads=$loads, totalram=$totalram, freeram=$freeram, sharedram=$sharedram, bufferram=$bufferram, totalswap=$totalswap, freeswap=$freeswap, procs=$procs, pad=$pad, totalhigh=$totalhigh, freehigh=$freehigh, memUnit=$memUnit, reserved=$reserved)"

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
                            FieldSpec("reserved", 256L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sysinfo(
                        (PrimitiveLayouts.U64).readNative(addr),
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
                        (PrimitiveArrayLayouts.uByteArray(256)).readNative(addr + 108L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.uptime)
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
                    (PrimitiveArrayLayouts.uByteArray(256)).writeNative(addr + 108L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sysinfo> = TYPE_LAYOUT
    }
}

public open class MqAttr(
    public var mqFlags: CLong,
    public var mqMaxmsg: CLong,
    public var mqMsgsize: CLong,
    public var mqCurmsgs: CLong,
    public var pad: LongArray,
) {
    public open fun clone(): MqAttr = MqAttr(mqFlags, mqMaxmsg, mqMsgsize, mqCurmsgs, pad)

    override fun toString(): String = "MqAttr(mqFlags=$mqFlags, mqMaxmsg=$mqMaxmsg, mqMsgsize=$mqMsgsize, mqCurmsgs=$mqCurmsgs, pad=$pad)"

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
                            FieldSpec("pad", 32L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MqAttr(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveArrayLayouts.longArray(4)).readNative(addr + 32L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.mqFlags)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.mqMaxmsg)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.mqMsgsize)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.mqCurmsgs)
                    (PrimitiveArrayLayouts.longArray(4)).writeNative(addr + 32L, value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<MqAttr> = TYPE_LAYOUT
    }
}

public open class PthreadCondT(
    public var size: UByteArray,
) {
    public open fun clone(): PthreadCondT = PthreadCondT(size)

    override fun toString(): String = "PthreadCondT(size=$size)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadCondT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadCondT",
                    fields =
                        listOf(
                            FieldSpec("size", ((SIZEOF_PTHREAD_COND_T).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondT(
                        (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_COND_T)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_COND_T)).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadCondT> = TYPE_LAYOUT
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

    internal constructor(priv: DoubleArray, fieldLayout: TypeLayout<DoubleArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(priv, AlignedTypeLayout(fieldLayout, 8L)), AlignedTypeLayout(fieldLayout, 8L))

    public fun pointerLayout(): TypeLayout<MaxAlignT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> MaxAlignT(ptr, layout) }, { it.priv })

    public open fun clone(): MaxAlignT = MaxAlignT(priv, fieldLayout)

    public companion object {
        public operator fun invoke(priv: DoubleArray, fieldLayout: TypeLayout<DoubleArray> = NativeHandleTypeLayout()): MaxAlignT = MaxAlignT(priv, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<DoubleArray> = NativeHandleTypeLayout()): MaxAlignT = MaxAlignT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<MaxAlignT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.doubleArray(3), 8L), { ptr, layout -> MaxAlignT(ptr, layout) }, { it.priv })
    }
}
