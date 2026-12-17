// port-lint: source unix/linux_like/linux_l4re_shared.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.CcT
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.IFNAMSIZ
import io.github.kotlinmania.libc.unix.In6Addr
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.Timespec
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.android.RLIM_INFINITY
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.ModeT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.SocklenT
import io.github.kotlinmania.libc.unix.linuxlike.linux.DevT
import io.github.kotlinmania.libc.unix.linuxlike.linux.Ino64T
import io.github.kotlinmania.libc.unix.linuxlike.linux.NfdsT
import io.github.kotlinmania.libc.unix.linuxlike.linux.NlItem
import io.github.kotlinmania.libc.unix.linuxlike.linux.PthreadOnceT
import io.github.kotlinmania.libc.unix.linuxlike.linux.Rlim64T
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.Cmsghdr
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.Msghdr
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.InoT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.RlimT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.RegoffT
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUchar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUshort
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.NativeHandleTypeLayout
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.mem.rustDerefPtr
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.mem.sizeOfVal
import io.github.kotlinmania.rustlang.core.num.countOnes
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.cast
import io.github.kotlinmania.rustlang.core.ptr.constptr.wrappingAdd
import io.github.kotlinmania.rustlang.core.slice.get
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toUsize

public typealias Elf32Half = UShort

public typealias Elf32Word = UInt

public typealias Elf32Off = UInt

public typealias Elf32Addr = UInt

public typealias Elf32Xword = ULong

public typealias Elf32Sword = Int

public typealias Elf64Half = UShort

public typealias Elf64Word = UInt

public typealias Elf64Off = ULong

public typealias Elf64Addr = ULong

public typealias Elf64Xword = ULong

public typealias Elf64Sxword = Long

public typealias Elf64Sword = Int

public typealias Elf32Section = UShort

public typealias Elf64Section = UShort

public typealias Elf32Relr = Elf32Word

public typealias Elf64Relr = Elf32Xword

public typealias Elf32Rel = CAnonymousElf32Rel

public typealias Elf64Rel = CAnonymousElf64Rel

public typealias Elf32Rela = CAnonymousElf32Rela

public typealias Elf64Rela = CAnonymousElf64Rela

public typealias IconvT = MutPtr

public open class Fpos64T(
    public val handle: Long = -1L,
) {
    public val ptr: Long get() = handle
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

    override fun toString(): String = "glob_t { gl_pathc: $glPathc, gl_pathv: $glPathv, gl_offs: $glOffs, gl_flags: $glFlags, __unused1: $unused1, __unused2: $unused2, __unused3: $unused3, __unused4: $unused4, __unused5: $unused5 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<GlobT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "GlobT",
                    fields =
                        listOf(
                            FieldSpec("glPathc", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("glPathv", 8L, 8L),
                            FieldSpec("glOffs", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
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
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glPathc")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glPathv")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glOffs")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glFlags")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused3")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused4")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused5")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glPathc"), value.glPathc)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glPathv"), value.glPathv)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glOffs"), value.glOffs)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glFlags"), value.glFlags)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1"), value.unused1)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2"), value.unused2)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused3"), value.unused3)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused4"), value.unused4)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused5"), value.unused5)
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

    override fun toString(): String = "passwd { pw_name: $pwName, pw_passwd: $pwPasswd, pw_uid: $pwUid, pw_gid: $pwGid, pw_gecos: $pwGecos, pw_dir: $pwDir, pw_shell: $pwShell }"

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

    override fun toString(): String = "spwd { sp_namp: $spNamp, sp_pwdp: $spPwdp, sp_lstchg: $spLstchg, sp_min: $spMin, sp_max: $spMax, sp_warn: $spWarn, sp_inact: $spInact, sp_expire: $spExpire, sp_flag: $spFlag }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Spwd> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Spwd",
                    fields =
                        listOf(
                            FieldSpec("spNamp", 8L, 8L),
                            FieldSpec("spPwdp", 8L, 8L),
                            FieldSpec("spLstchg", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("spMin", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("spMax", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("spWarn", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("spInact", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("spExpire", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("spFlag", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Spwd(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spLstchg")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spMin")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spMax")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spWarn")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spInact")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spExpire")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spFlag")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.spNamp)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.spPwdp)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spLstchg"), value.spLstchg)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spMin"), value.spMin)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spMax"), value.spMax)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spWarn"), value.spWarn)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spInact"), value.spInact)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spExpire"), value.spExpire)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spFlag"), value.spFlag)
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

public open class FsidT(
    public var value: MutableList<CInt>,
) {
    public open fun clone(): FsidT = FsidT(value.toMutableList())

    override fun toString(): String = "fsid_t { __val: $value }"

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

public open class PacketMreq(
    public var mrIfindex: CInt,
    public var mrType: CUshort,
    public var mrAlen: CUshort,
    public var mrAddress: MutableList<CUchar>,
) {
    public open fun clone(): PacketMreq = PacketMreq(mrIfindex, mrType, mrAlen, mrAddress.toMutableList())

    override fun toString(): String = "packet_mreq { mr_ifindex: $mrIfindex, mr_type: $mrType, mr_alen: $mrAlen, mr_address: $mrAddress }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PacketMreq> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PacketMreq",
                    fields =
                        listOf(
                            FieldSpec("mrIfindex", 4L, 4L),
                            FieldSpec("mrType", 2L, 2L),
                            FieldSpec("mrAlen", 2L, 2L),
                            FieldSpec("mrAddress", 8L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PacketMreq(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 6L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 8)).readNative(addr + 8L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.mrIfindex)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 4L, value.mrType)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 6L, value.mrAlen)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 8)).writeNative(addr + 8L, value.mrAddress)
                },
            )

        public fun typeLayout(): StructTypeLayout<PacketMreq> = TYPE_LAYOUT
    }
}

public open class CpuSetT(
    public var bits: ULongArray,
) {
    public open fun clone(): CpuSetT = CpuSetT(bits.copyOf())

    override fun toString(): String = "cpu_set_t { bits: ${bits.asList()} }"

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

public open class Sembuf(
    public var semNum: CUshort,
    public var semOp: CShort,
    public var semFlg: CShort,
) {
    public open fun clone(): Sembuf = Sembuf(semNum, semOp, semFlg)

    override fun toString(): String = "sembuf { sem_num: $semNum, sem_op: $semOp, sem_flg: $semFlg }"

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
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.semNum)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 2L, value.semOp)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 4L, value.semFlg)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sembuf> = TYPE_LAYOUT
    }
}

public open class DlPhdrInfo internal constructor(
    public var dlpiAddr: Elf64Addr,
    dlpiNameCtorArg: ConstPtr,
    dlpiPhdrCtorArg: ConstPtr,
    public var dlpiPhnum: Elf64Half,
    // As of uClibc 1.0.36, the following fields are
    // gated behind a "#if 0" block which always evaluates
    // to false. So I'm just removing these, and if uClibc changes
    // the #if block in the future to include the following fields, these
    // will probably need including here. tsidea, skrap
    // QNX (NTO) platform does not define these fields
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

public open class Elf32Ehdr(
    public var eIdent: MutableList<CUchar>,
    public var eType: Elf32Half,
    public var eMachine: Elf32Half,
    public var eVersion: Elf32Word,
    public var eEntry: Elf32Addr,
    public var ePhoff: Elf32Off,
    public var eShoff: Elf32Off,
    public var eFlags: Elf32Word,
    public var eEhsize: Elf32Half,
    public var ePhentsize: Elf32Half,
    public var ePhnum: Elf32Half,
    public var eShentsize: Elf32Half,
    public var eShnum: Elf32Half,
    public var eShstrndx: Elf32Half,
) {
    public open fun clone(): Elf32Ehdr = Elf32Ehdr(eIdent.toMutableList(), eType, eMachine, eVersion, eEntry, ePhoff, eShoff, eFlags, eEhsize, ePhentsize, ePhnum, eShentsize, eShnum, eShstrndx)

    override fun toString(): String = "Elf32_Ehdr { e_ident: $eIdent, e_type: $eType, e_machine: $eMachine, e_version: $eVersion, e_entry: $eEntry, e_phoff: $ePhoff, e_shoff: $eShoff, e_flags: $eFlags, e_ehsize: $eEhsize, e_phentsize: $ePhentsize, e_phnum: $ePhnum, e_shentsize: $eShentsize, e_shnum: $eShnum, e_shstrndx: $eShstrndx }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf32Ehdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf32Ehdr",
                    fields =
                        listOf(
                            FieldSpec("eIdent", 16L, 1L),
                            FieldSpec("eType", 2L, 2L),
                            FieldSpec("eMachine", 2L, 2L),
                            FieldSpec("eVersion", 4L, 4L),
                            FieldSpec("eEntry", 4L, 4L),
                            FieldSpec("ePhoff", 4L, 4L),
                            FieldSpec("eShoff", 4L, 4L),
                            FieldSpec("eFlags", 4L, 4L),
                            FieldSpec("eEhsize", 2L, 2L),
                            FieldSpec("ePhentsize", 2L, 2L),
                            FieldSpec("ePhnum", 2L, 2L),
                            FieldSpec("eShentsize", 2L, 2L),
                            FieldSpec("eShnum", 2L, 2L),
                            FieldSpec("eShstrndx", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf32Ehdr(
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 16)).readNative(addr).toMutableList(),
                        (PrimitiveLayouts.U16).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 18L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U16).readNative(addr + 40L),
                        (PrimitiveLayouts.U16).readNative(addr + 42L),
                        (PrimitiveLayouts.U16).readNative(addr + 44L),
                        (PrimitiveLayouts.U16).readNative(addr + 46L),
                        (PrimitiveLayouts.U16).readNative(addr + 48L),
                        (PrimitiveLayouts.U16).readNative(addr + 50L),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 16)).writeNative(addr, value.eIdent)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.eType)
                    (PrimitiveLayouts.U16).writeNative(addr + 18L, value.eMachine)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.eVersion)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.eEntry)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.ePhoff)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.eShoff)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.eFlags)
                    (PrimitiveLayouts.U16).writeNative(addr + 40L, value.eEhsize)
                    (PrimitiveLayouts.U16).writeNative(addr + 42L, value.ePhentsize)
                    (PrimitiveLayouts.U16).writeNative(addr + 44L, value.ePhnum)
                    (PrimitiveLayouts.U16).writeNative(addr + 46L, value.eShentsize)
                    (PrimitiveLayouts.U16).writeNative(addr + 48L, value.eShnum)
                    (PrimitiveLayouts.U16).writeNative(addr + 50L, value.eShstrndx)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf32Ehdr> = TYPE_LAYOUT
    }
}

public open class Elf64Ehdr(
    public var eIdent: MutableList<CUchar>,
    public var eType: Elf64Half,
    public var eMachine: Elf64Half,
    public var eVersion: Elf64Word,
    public var eEntry: Elf64Addr,
    public var ePhoff: Elf64Off,
    public var eShoff: Elf64Off,
    public var eFlags: Elf64Word,
    public var eEhsize: Elf64Half,
    public var ePhentsize: Elf64Half,
    public var ePhnum: Elf64Half,
    public var eShentsize: Elf64Half,
    public var eShnum: Elf64Half,
    public var eShstrndx: Elf64Half,
) {
    public open fun clone(): Elf64Ehdr = Elf64Ehdr(eIdent.toMutableList(), eType, eMachine, eVersion, eEntry, ePhoff, eShoff, eFlags, eEhsize, ePhentsize, ePhnum, eShentsize, eShnum, eShstrndx)

    override fun toString(): String = "Elf64_Ehdr { e_ident: $eIdent, e_type: $eType, e_machine: $eMachine, e_version: $eVersion, e_entry: $eEntry, e_phoff: $ePhoff, e_shoff: $eShoff, e_flags: $eFlags, e_ehsize: $eEhsize, e_phentsize: $ePhentsize, e_phnum: $ePhnum, e_shentsize: $eShentsize, e_shnum: $eShnum, e_shstrndx: $eShstrndx }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf64Ehdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf64Ehdr",
                    fields =
                        listOf(
                            FieldSpec("eIdent", 16L, 1L),
                            FieldSpec("eType", 2L, 2L),
                            FieldSpec("eMachine", 2L, 2L),
                            FieldSpec("eVersion", 4L, 4L),
                            FieldSpec("eEntry", 8L, 8L),
                            FieldSpec("ePhoff", 8L, 8L),
                            FieldSpec("eShoff", 8L, 8L),
                            FieldSpec("eFlags", 4L, 4L),
                            FieldSpec("eEhsize", 2L, 2L),
                            FieldSpec("ePhentsize", 2L, 2L),
                            FieldSpec("ePhnum", 2L, 2L),
                            FieldSpec("eShentsize", 2L, 2L),
                            FieldSpec("eShnum", 2L, 2L),
                            FieldSpec("eShstrndx", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf64Ehdr(
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 16)).readNative(addr).toMutableList(),
                        (PrimitiveLayouts.U16).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 18L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 48L),
                        (PrimitiveLayouts.U16).readNative(addr + 52L),
                        (PrimitiveLayouts.U16).readNative(addr + 54L),
                        (PrimitiveLayouts.U16).readNative(addr + 56L),
                        (PrimitiveLayouts.U16).readNative(addr + 58L),
                        (PrimitiveLayouts.U16).readNative(addr + 60L),
                        (PrimitiveLayouts.U16).readNative(addr + 62L),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 16)).writeNative(addr, value.eIdent)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.eType)
                    (PrimitiveLayouts.U16).writeNative(addr + 18L, value.eMachine)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.eVersion)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.eEntry)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.ePhoff)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.eShoff)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.eFlags)
                    (PrimitiveLayouts.U16).writeNative(addr + 52L, value.eEhsize)
                    (PrimitiveLayouts.U16).writeNative(addr + 54L, value.ePhentsize)
                    (PrimitiveLayouts.U16).writeNative(addr + 56L, value.ePhnum)
                    (PrimitiveLayouts.U16).writeNative(addr + 58L, value.eShentsize)
                    (PrimitiveLayouts.U16).writeNative(addr + 60L, value.eShnum)
                    (PrimitiveLayouts.U16).writeNative(addr + 62L, value.eShstrndx)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf64Ehdr> = TYPE_LAYOUT
    }
}

public open class Elf32Sym(
    public var stName: Elf32Word,
    public var stValue: Elf32Addr,
    public var stSize: Elf32Word,
    public var stInfo: CUchar,
    public var stOther: CUchar,
    public var stShndx: Elf32Section,
) {
    public open fun clone(): Elf32Sym = Elf32Sym(stName, stValue, stSize, stInfo, stOther, stShndx)

    override fun toString(): String = "Elf32_Sym { st_name: $stName, st_value: $stValue, st_size: $stSize, st_info: $stInfo, st_other: $stOther, st_shndx: $stShndx }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf32Sym> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf32Sym",
                    fields =
                        listOf(
                            FieldSpec("stName", 4L, 4L),
                            FieldSpec("stValue", 4L, 4L),
                            FieldSpec("stSize", 4L, 4L),
                            FieldSpec("stInfo", 1L, 1L),
                            FieldSpec("stOther", 1L, 1L),
                            FieldSpec("stShndx", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf32Sym(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 12L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 13L),
                        (PrimitiveLayouts.U16).readNative(addr + 14L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.stName)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.stValue)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.stSize)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 12L, value.stInfo)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 13L, value.stOther)
                    (PrimitiveLayouts.U16).writeNative(addr + 14L, value.stShndx)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf32Sym> = TYPE_LAYOUT
    }
}

public open class Elf64Sym(
    public var stName: Elf64Word,
    public var stInfo: CUchar,
    public var stOther: CUchar,
    public var stShndx: Elf64Section,
    public var stValue: Elf64Addr,
    public var stSize: Elf64Xword,
) {
    public open fun clone(): Elf64Sym = Elf64Sym(stName, stInfo, stOther, stShndx, stValue, stSize)

    override fun toString(): String = "Elf64_Sym { st_name: $stName, st_info: $stInfo, st_other: $stOther, st_shndx: $stShndx, st_value: $stValue, st_size: $stSize }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf64Sym> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf64Sym",
                    fields =
                        listOf(
                            FieldSpec("stName", 4L, 4L),
                            FieldSpec("stInfo", 1L, 1L),
                            FieldSpec("stOther", 1L, 1L),
                            FieldSpec("stShndx", 2L, 2L),
                            FieldSpec("stValue", 8L, 8L),
                            FieldSpec("stSize", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf64Sym(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 5L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.stName)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 4L, value.stInfo)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 5L, value.stOther)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.stShndx)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.stValue)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.stSize)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf64Sym> = TYPE_LAYOUT
    }
}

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

public open class Elf32Shdr(
    public var shName: Elf32Word,
    public var shType: Elf32Word,
    public var shFlags: Elf32Word,
    public var shAddr: Elf32Addr,
    public var shOffset: Elf32Off,
    public var shSize: Elf32Word,
    public var shLink: Elf32Word,
    public var shInfo: Elf32Word,
    public var shAddralign: Elf32Word,
    public var shEntsize: Elf32Word,
) {
    public open fun clone(): Elf32Shdr = Elf32Shdr(shName, shType, shFlags, shAddr, shOffset, shSize, shLink, shInfo, shAddralign, shEntsize)

    override fun toString(): String = "Elf32_Shdr { sh_name: $shName, sh_type: $shType, sh_flags: $shFlags, sh_addr: $shAddr, sh_offset: $shOffset, sh_size: $shSize, sh_link: $shLink, sh_info: $shInfo, sh_addralign: $shAddralign, sh_entsize: $shEntsize }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf32Shdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf32Shdr",
                    fields =
                        listOf(
                            FieldSpec("shName", 4L, 4L),
                            FieldSpec("shType", 4L, 4L),
                            FieldSpec("shFlags", 4L, 4L),
                            FieldSpec("shAddr", 4L, 4L),
                            FieldSpec("shOffset", 4L, 4L),
                            FieldSpec("shSize", 4L, 4L),
                            FieldSpec("shLink", 4L, 4L),
                            FieldSpec("shInfo", 4L, 4L),
                            FieldSpec("shAddralign", 4L, 4L),
                            FieldSpec("shEntsize", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf32Shdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.shName)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.shType)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.shFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.shAddr)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.shOffset)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.shSize)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.shLink)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.shInfo)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.shAddralign)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.shEntsize)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf32Shdr> = TYPE_LAYOUT
    }
}

public open class Elf64Shdr(
    public var shName: Elf64Word,
    public var shType: Elf64Word,
    public var shFlags: Elf64Xword,
    public var shAddr: Elf64Addr,
    public var shOffset: Elf64Off,
    public var shSize: Elf64Xword,
    public var shLink: Elf64Word,
    public var shInfo: Elf64Word,
    public var shAddralign: Elf64Xword,
    public var shEntsize: Elf64Xword,
) {
    public open fun clone(): Elf64Shdr = Elf64Shdr(shName, shType, shFlags, shAddr, shOffset, shSize, shLink, shInfo, shAddralign, shEntsize)

    override fun toString(): String = "Elf64_Shdr { sh_name: $shName, sh_type: $shType, sh_flags: $shFlags, sh_addr: $shAddr, sh_offset: $shOffset, sh_size: $shSize, sh_link: $shLink, sh_info: $shInfo, sh_addralign: $shAddralign, sh_entsize: $shEntsize }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf64Shdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf64Shdr",
                    fields =
                        listOf(
                            FieldSpec("shName", 4L, 4L),
                            FieldSpec("shType", 4L, 4L),
                            FieldSpec("shFlags", 8L, 8L),
                            FieldSpec("shAddr", 8L, 8L),
                            FieldSpec("shOffset", 8L, 8L),
                            FieldSpec("shSize", 8L, 8L),
                            FieldSpec("shLink", 4L, 4L),
                            FieldSpec("shInfo", 4L, 4L),
                            FieldSpec("shAddralign", 8L, 8L),
                            FieldSpec("shEntsize", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf64Shdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 44L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.shName)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.shType)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.shFlags)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.shAddr)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.shOffset)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.shSize)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.shLink)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.shInfo)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.shAddralign)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.shEntsize)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf64Shdr> = TYPE_LAYOUT
    }
}

public open class CAnonymousElf32Rel(
    public var rOffset: Elf32Addr,
    public var rInfo: Elf32Word,
) {
    public open fun clone(): CAnonymousElf32Rel = CAnonymousElf32Rel(rOffset, rInfo)

    override fun toString(): String = "__c_anonymous_elf32_rel { r_offset: $rOffset, r_info: $rInfo }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousElf32Rel> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousElf32Rel",
                    fields =
                        listOf(
                            FieldSpec("rOffset", 4L, 4L),
                            FieldSpec("rInfo", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousElf32Rel(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.rOffset)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.rInfo)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousElf32Rel> = TYPE_LAYOUT
    }
}

public open class CAnonymousElf64Rel(
    public var rOffset: Elf64Addr,
    public var rInfo: Elf64Xword,
) {
    public open fun clone(): CAnonymousElf64Rel = CAnonymousElf64Rel(rOffset, rInfo)

    override fun toString(): String = "__c_anonymous_elf64_rel { r_offset: $rOffset, r_info: $rInfo }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousElf64Rel> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousElf64Rel",
                    fields =
                        listOf(
                            FieldSpec("rOffset", 8L, 8L),
                            FieldSpec("rInfo", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousElf64Rel(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.rOffset)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.rInfo)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousElf64Rel> = TYPE_LAYOUT
    }
}

public open class Ucred(
    public var pid: PidT,
    public var uid: UidT,
    public var gid: GidT,
) {
    public open fun clone(): Ucred = Ucred(pid, uid, gid)

    override fun toString(): String = "ucred { pid: $pid, uid: $uid, gid: $gid }"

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

public open class Mntent internal constructor(
    mntFsnameCtorArg: MutPtr,
    mntDirCtorArg: MutPtr,
    mntTypeCtorArg: MutPtr,
    mntOptsCtorArg: MutPtr,
    public var mntFreq: CInt,
    public var mntPassno: CInt,
) {
    public var mntFsname: MutPtr = mntFsnameCtorArg
        internal set

    public var mntDir: MutPtr = mntDirCtorArg
        internal set

    public var mntType: MutPtr = mntTypeCtorArg
        internal set

    public var mntOpts: MutPtr = mntOptsCtorArg
        internal set

    public open fun clone(): Mntent = Mntent(mntFsname, mntDir, mntType, mntOpts, mntFreq, mntPassno)

    override fun toString(): String = "mntent { mnt_fsname: $mntFsname, mnt_dir: $mntDir, mnt_type: $mntType, mnt_opts: $mntOpts, mnt_freq: $mntFreq, mnt_passno: $mntPassno }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Mntent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Mntent",
                    fields =
                        listOf(
                            FieldSpec("mntFsname", 8L, 8L),
                            FieldSpec("mntDir", 8L, 8L),
                            FieldSpec("mntType", 8L, 8L),
                            FieldSpec("mntOpts", 8L, 8L),
                            FieldSpec("mntFreq", 4L, 4L),
                            FieldSpec("mntPassno", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Mntent(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 32L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 36L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.mntFsname)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.mntDir)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.mntType)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.mntOpts)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 32L, value.mntFreq)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 36L, value.mntPassno)
                },
            )

        public fun typeLayout(): StructTypeLayout<Mntent> = TYPE_LAYOUT

        public operator fun invoke(
            mntFsname: MutPtr,
            mntDir: MutPtr,
            mntType: MutPtr,
            mntOpts: MutPtr,
            mntFreq: CInt,
            mntPassno: CInt,
        ): Mntent =
            Mntent(
                mntFsnameCtorArg = mntFsname,
                mntDirCtorArg = mntDir,
                mntTypeCtorArg = mntType,
                mntOptsCtorArg = mntOpts,
                mntFreq = mntFreq,
                mntPassno = mntPassno,
            )
    }
}

public open class In6Pktinfo(
    public var ipi6Addr: In6Addr,
    public var ipi6Ifindex: CUint,
) {
    public open fun clone(): In6Pktinfo = In6Pktinfo(ipi6Addr.clone(), ipi6Ifindex)

    override fun toString(): String = "in6_pktinfo { ipi6_addr: $ipi6Addr, ipi6_ifindex: $ipi6Ifindex }"

    public companion object
}

public open class ArpdRequest(
    public var req: CUshort,
    public var ip: UInt,
    public var dev: CUlong,
    public var stamp: CUlong,
    public var updated: CUlong,
    public var ha: MutableList<CUchar>,
) {
    public open fun clone(): ArpdRequest = ArpdRequest(req, ip, dev, stamp, updated, ha.toMutableList())

    override fun toString(): String = "arpd_request { req: $req, ip: $ip, dev: $dev, stamp: $stamp, updated: $updated, ha: $ha }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ArpdRequest> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ArpdRequest",
                    fields =
                        listOf(
                            FieldSpec("req", 2L, 2L),
                            FieldSpec("ip", 4L, 4L),
                            FieldSpec("dev", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("stamp", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("updated", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("ha", ((MAX_ADDR_LEN).toLong() * (PrimitiveLayouts.C_UCHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ArpdRequest(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dev")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stamp")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("updated")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, MAX_ADDR_LEN.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ha")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.req)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.ip)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dev"), value.dev)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stamp"), value.stamp)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("updated"), value.updated)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, MAX_ADDR_LEN.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ha"), value.ha)
                },
            )

        public fun typeLayout(): StructTypeLayout<ArpdRequest> = TYPE_LAYOUT
    }
}

public open class RegmatchT(
    public var rmSo: RegoffT,
    public var rmEo: RegoffT,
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
                            FieldSpec("rmSo", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("rmEo", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    RegmatchT(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rmSo")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rmEo")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rmSo"), value.rmSo)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rmEo"), value.rmEo)
                },
            )

        public fun typeLayout(): StructTypeLayout<RegmatchT> = TYPE_LAYOUT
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

public open class Rlimit64(
    public var rlimCur: Rlim64T,
    public var rlimMax: Rlim64T,
) {
    public open fun clone(): Rlimit64 = Rlimit64(rlimCur, rlimMax)

    override fun toString(): String = "rlimit64 { rlim_cur: $rlimCur, rlim_max: $rlimMax }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Rlimit64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Rlimit64",
                    fields =
                        listOf(
                            FieldSpec("rlimCur", 8L, 8L),
                            FieldSpec("rlimMax", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Rlimit64(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.rlimCur)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.rlimMax)
                },
            )

        public fun typeLayout(): StructTypeLayout<Rlimit64> = TYPE_LAYOUT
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

public open class Dirent(
    public var dIno: InoT,
    public var dOff: OffT,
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
    public var dIno: Ino64T,
    public var dOff: Off64T,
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

public open class CAnonymousElf32Rela(
    public var rOffset: Elf32Addr,
    public var rInfo: Elf32Word,
    public var rAddend: Elf32Sword,
) {
    public open fun clone(): CAnonymousElf32Rela = CAnonymousElf32Rela(rOffset, rInfo, rAddend)

    override fun toString(): String = "__c_anonymous_elf32_rela { r_offset: $rOffset, r_info: $rInfo, r_addend: $rAddend }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousElf32Rela> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousElf32Rela",
                    fields =
                        listOf(
                            FieldSpec("rOffset", 4L, 4L),
                            FieldSpec("rInfo", 4L, 4L),
                            FieldSpec("rAddend", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousElf32Rela(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.rOffset)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.rInfo)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.rAddend)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousElf32Rela> = TYPE_LAYOUT
    }
}

public open class CAnonymousElf64Rela(
    public var rOffset: Elf64Addr,
    public var rInfo: Elf64Xword,
    public var rAddend: Elf64Sxword,
) {
    public open fun clone(): CAnonymousElf64Rela = CAnonymousElf64Rela(rOffset, rInfo, rAddend)

    override fun toString(): String = "__c_anonymous_elf64_rela { r_offset: $rOffset, r_info: $rInfo, r_addend: $rAddend }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousElf64Rela> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousElf64Rela",
                    fields =
                        listOf(
                            FieldSpec("rOffset", 8L, 8L),
                            FieldSpec("rInfo", 8L, 8L),
                            FieldSpec("rAddend", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousElf64Rela(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.rOffset)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.rInfo)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.rAddend)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousElf64Rela> = TYPE_LAYOUT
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

/**
 * Structure used in SIOCGIFCONF request.  Used to retrieve interface configuration for
 * machine (useful for programs which must know all networks accessible).
 */
public open class Ifconf(
    /**
     * Size of buffer
     */
    public var ifcLen: CInt,
    public var ifcIfcu: CAnonymousIfcIfcu,
) {
    public open fun clone(): Ifconf = Ifconf(ifcLen, ifcIfcu)

    override fun toString(): String = "ifconf { ifc_len: $ifcLen, ifc_ifcu: $ifcIfcu }"

    public companion object
}

public val DATE_BASE: NlItem = 0x20000.toCInt()

public val ABDAY_1: NlItem = DATE_BASE

public val ABDAY_2: NlItem = DATE_BASE + 0x1.toCInt()

public val ABDAY_3: NlItem = DATE_BASE + 0x2.toCInt()

public val ABDAY_4: NlItem = DATE_BASE + 0x3.toCInt()

public val ABDAY_5: NlItem = DATE_BASE + 0x4.toCInt()

public val ABDAY_6: NlItem = DATE_BASE + 0x5.toCInt()

public val ABDAY_7: NlItem = DATE_BASE + 0x6.toCInt()

public val DAY_1: NlItem = DATE_BASE + 0x7.toCInt()

public val DAY_2: NlItem = DATE_BASE + 0x8.toCInt()

public val DAY_3: NlItem = DATE_BASE + 0x9.toCInt()

public val DAY_4: NlItem = DATE_BASE + 0xA.toCInt()

public val DAY_5: NlItem = DATE_BASE + 0xB.toCInt()

public val DAY_6: NlItem = DATE_BASE + 0xC.toCInt()

public val DAY_7: NlItem = DATE_BASE + 0xD.toCInt()

public val ABMON_1: NlItem = DATE_BASE + 0xE.toCInt()

public val ABMON_2: NlItem = DATE_BASE + 0xF.toCInt()

public val ABMON_3: NlItem = DATE_BASE + 0x10.toCInt()

public val ABMON_4: NlItem = DATE_BASE + 0x11.toCInt()

public val ABMON_5: NlItem = DATE_BASE + 0x12.toCInt()

public val ABMON_6: NlItem = DATE_BASE + 0x13.toCInt()

public val ABMON_7: NlItem = DATE_BASE + 0x14.toCInt()

public val ABMON_8: NlItem = DATE_BASE + 0x15.toCInt()

public val ABMON_9: NlItem = DATE_BASE + 0x16.toCInt()

public val ABMON_10: NlItem = DATE_BASE + 0x17.toCInt()

public val ABMON_11: NlItem = DATE_BASE + 0x18.toCInt()

public val ABMON_12: NlItem = DATE_BASE + 0x19.toCInt()

public val MON_1: NlItem = DATE_BASE + 0x1A.toCInt()

public val MON_2: NlItem = DATE_BASE + 0x1B.toCInt()

public val MON_3: NlItem = DATE_BASE + 0x1C.toCInt()

public val MON_4: NlItem = DATE_BASE + 0x1D.toCInt()

public val MON_5: NlItem = DATE_BASE + 0x1E.toCInt()

public val MON_6: NlItem = DATE_BASE + 0x1F.toCInt()

public val MON_7: NlItem = DATE_BASE + 0x20.toCInt()

public val MON_8: NlItem = DATE_BASE + 0x21.toCInt()

public val MON_9: NlItem = DATE_BASE + 0x22.toCInt()

public val MON_10: NlItem = DATE_BASE + 0x23.toCInt()

public val MON_11: NlItem = DATE_BASE + 0x24.toCInt()

public val MON_12: NlItem = DATE_BASE + 0x25.toCInt()

public val AM_STR: NlItem = DATE_BASE + 0x26.toCInt()

public val PM_STR: NlItem = DATE_BASE + 0x27.toCInt()

public val D_T_FMT: NlItem = DATE_BASE + 0x28.toCInt()

public val D_FMT: NlItem = DATE_BASE + 0x29.toCInt()

public val T_FMT: NlItem = DATE_BASE + 0x2A.toCInt()

public val T_FMT_AMPM: NlItem = DATE_BASE + 0x2B.toCInt()

public val ERA: NlItem = DATE_BASE + 0x2C.toCInt()

public val ERA_D_FMT: NlItem = DATE_BASE + 0x2E.toCInt()

public val ALT_DIGITS: NlItem = DATE_BASE + 0x2F.toCInt()

public val ERA_D_T_FMT: NlItem = DATE_BASE + 0x30.toCInt()

public val ERA_T_FMT: NlItem = DATE_BASE + 0x31.toCInt()

public val CODESET: NlItem = 14.toCInt()

public val CRNCYSTR: NlItem = 0x4000F.toCInt()

public val RADIXCHAR: NlItem = 0x10000.toCInt()

public val THOUSEP: NlItem = 0x10001.toCInt()

public val YESEXPR: NlItem = 0x50000.toCInt()

public val NOEXPR: NlItem = 0x50001.toCInt()

public val YESSTR: NlItem = 0x50002.toCInt()

public val NOSTR: NlItem = 0x50003.toCInt()

public val RUSAGE_CHILDREN: CInt = -1.toCInt()

public val L_TMPNAM: CUint = 20u.toCUint()

public val PC_LINK_MAX: CInt = 0.toCInt()

public val PC_MAX_CANON: CInt = 1.toCInt()

public val PC_MAX_INPUT: CInt = 2.toCInt()

public val PC_NAME_MAX: CInt = 3.toCInt()

public val PC_PATH_MAX: CInt = 4.toCInt()

public val PC_PIPE_BUF: CInt = 5.toCInt()

public val PC_CHOWN_RESTRICTED: CInt = 6.toCInt()

public val PC_NO_TRUNC: CInt = 7.toCInt()

public val PC_VDISABLE: CInt = 8.toCInt()

public val PC_SYNC_IO: CInt = 9.toCInt()

public val PC_ASYNC_IO: CInt = 10.toCInt()

public val PC_PRIO_IO: CInt = 11.toCInt()

public val PC_SOCK_MAXBUF: CInt = 12.toCInt()

public val PC_FILESIZEBITS: CInt = 13.toCInt()

public val PC_REC_INCR_XFER_SIZE: CInt = 14.toCInt()

public val PC_REC_MAX_XFER_SIZE: CInt = 15.toCInt()

public val PC_REC_MIN_XFER_SIZE: CInt = 16.toCInt()

public val PC_REC_XFER_ALIGN: CInt = 17.toCInt()

public val PC_ALLOC_SIZE_MIN: CInt = 18.toCInt()

public val PC_SYMLINK_MAX: CInt = 19.toCInt()

public val PC_2_SYMLINKS: CInt = 20.toCInt()

public val SC_ARG_MAX: CInt = 0.toCInt()

public val SC_CHILD_MAX: CInt = 1.toCInt()

public val SC_CLK_TCK: CInt = 2.toCInt()

public val SC_NGROUPS_MAX: CInt = 3.toCInt()

public val SC_OPEN_MAX: CInt = 4.toCInt()

public val SC_STREAM_MAX: CInt = 5.toCInt()

public val SC_TZNAME_MAX: CInt = 6.toCInt()

public val SC_JOB_CONTROL: CInt = 7.toCInt()

public val SC_SAVED_IDS: CInt = 8.toCInt()

public val SC_REALTIME_SIGNALS: CInt = 9.toCInt()

public val SC_PRIORITY_SCHEDULING: CInt = 10.toCInt()

public val SC_TIMERS: CInt = 11.toCInt()

public val SC_ASYNCHRONOUS_IO: CInt = 12.toCInt()

public val SC_PRIORITIZED_IO: CInt = 13.toCInt()

public val SC_SYNCHRONIZED_IO: CInt = 14.toCInt()

public val SC_FSYNC: CInt = 15.toCInt()

public val SC_MAPPED_FILES: CInt = 16.toCInt()

public val SC_MEMLOCK: CInt = 17.toCInt()

public val SC_MEMLOCK_RANGE: CInt = 18.toCInt()

public val SC_MEMORY_PROTECTION: CInt = 19.toCInt()

public val SC_MESSAGE_PASSING: CInt = 20.toCInt()

public val SC_SEMAPHORES: CInt = 21.toCInt()

public val SC_SHARED_MEMORY_OBJECTS: CInt = 22.toCInt()

public val SC_AIO_LISTIO_MAX: CInt = 23.toCInt()

public val SC_AIO_MAX: CInt = 24.toCInt()

public val SC_AIO_PRIO_DELTA_MAX: CInt = 25.toCInt()

public val SC_DELAYTIMER_MAX: CInt = 26.toCInt()

public val SC_MQ_OPEN_MAX: CInt = 27.toCInt()

public val SC_MQ_PRIO_MAX: CInt = 28.toCInt()

public val SC_VERSION: CInt = 29.toCInt()

public val SC_PAGESIZE: CInt = 30.toCInt()

public val SC_PAGE_SIZE: CInt = SC_PAGESIZE

public val SC_RTSIG_MAX: CInt = 31.toCInt()

public val SC_SEM_NSEMS_MAX: CInt = 32.toCInt()

public val SC_SEM_VALUE_MAX: CInt = 33.toCInt()

public val SC_SIGQUEUE_MAX: CInt = 34.toCInt()

public val SC_TIMER_MAX: CInt = 35.toCInt()

public val SC_BC_BASE_MAX: CInt = 36.toCInt()

public val SC_BC_DIM_MAX: CInt = 37.toCInt()

public val SC_BC_SCALE_MAX: CInt = 38.toCInt()

public val SC_BC_STRING_MAX: CInt = 39.toCInt()

public val SC_COLL_WEIGHTS_MAX: CInt = 40.toCInt()

public val SC_EXPR_NEST_MAX: CInt = 42.toCInt()

public val SC_LINE_MAX: CInt = 43.toCInt()

public val SC_RE_DUP_MAX: CInt = 44.toCInt()

public val SC_2_VERSION: CInt = 46.toCInt()

public val SC_2_C_BIND: CInt = 47.toCInt()

public val SC_2_C_DEV: CInt = 48.toCInt()

public val SC_2_FORT_DEV: CInt = 49.toCInt()

public val SC_2_FORT_RUN: CInt = 50.toCInt()

public val SC_2_SW_DEV: CInt = 51.toCInt()

public val SC_2_LOCALEDEF: CInt = 52.toCInt()

public val SC_UIO_MAXIOV: CInt = 60.toCInt()

public val SC_IOV_MAX: CInt = 60.toCInt()

public val SC_THREADS: CInt = 67.toCInt()

public val SC_THREAD_SAFE_FUNCTIONS: CInt = 68.toCInt()

public val SC_GETGR_R_SIZE_MAX: CInt = 69.toCInt()

public val SC_GETPW_R_SIZE_MAX: CInt = 70.toCInt()

public val SC_LOGIN_NAME_MAX: CInt = 71.toCInt()

public val SC_TTY_NAME_MAX: CInt = 72.toCInt()

public val SC_THREAD_DESTRUCTOR_ITERATIONS: CInt = 73.toCInt()

public val SC_THREAD_KEYS_MAX: CInt = 74.toCInt()

public val SC_THREAD_STACK_MIN: CInt = 75.toCInt()

public val SC_THREAD_THREADS_MAX: CInt = 76.toCInt()

public val SC_THREAD_ATTR_STACKADDR: CInt = 77.toCInt()

public val SC_THREAD_ATTR_STACKSIZE: CInt = 78.toCInt()

public val SC_THREAD_PRIORITY_SCHEDULING: CInt = 79.toCInt()

public val SC_THREAD_PRIO_INHERIT: CInt = 80.toCInt()

public val SC_THREAD_PRIO_PROTECT: CInt = 81.toCInt()

public val SC_THREAD_PROCESS_SHARED: CInt = 82.toCInt()

public val SC_NPROCESSORS_CONF: CInt = 83.toCInt()

public val SC_NPROCESSORS_ONLN: CInt = 84.toCInt()

public val SC_PHYS_PAGES: CInt = 85.toCInt()

public val SC_AVPHYS_PAGES: CInt = 86.toCInt()

public val SC_ATEXIT_MAX: CInt = 87.toCInt()

public val SC_PASS_MAX: CInt = 88.toCInt()

public val SC_XOPEN_VERSION: CInt = 89.toCInt()

public val SC_XOPEN_XCU_VERSION: CInt = 90.toCInt()

public val SC_XOPEN_UNIX: CInt = 91.toCInt()

public val SC_XOPEN_CRYPT: CInt = 92.toCInt()

public val SC_XOPEN_ENH_I18N: CInt = 93.toCInt()

public val SC_XOPEN_SHM: CInt = 94.toCInt()

public val SC_2_CHAR_TERM: CInt = 95.toCInt()

public val SC_2_UPE: CInt = 97.toCInt()

public val SC_XOPEN_XPG2: CInt = 98.toCInt()

public val SC_XOPEN_XPG3: CInt = 99.toCInt()

public val SC_XOPEN_XPG4: CInt = 100.toCInt()

public val SC_NZERO: CInt = 109.toCInt()

public val SC_XBS5_ILP32_OFF32: CInt = 125.toCInt()

public val SC_XBS5_ILP32_OFFBIG: CInt = 126.toCInt()

public val SC_XBS5_LP64_OFF64: CInt = 127.toCInt()

public val SC_XBS5_LPBIG_OFFBIG: CInt = 128.toCInt()

public val SC_XOPEN_LEGACY: CInt = 129.toCInt()

public val SC_XOPEN_REALTIME: CInt = 130.toCInt()

public val SC_XOPEN_REALTIME_THREADS: CInt = 131.toCInt()

public val SC_ADVISORY_INFO: CInt = 132.toCInt()

public val SC_BARRIERS: CInt = 133.toCInt()

public val SC_CLOCK_SELECTION: CInt = 137.toCInt()

public val SC_CPUTIME: CInt = 138.toCInt()

public val SC_THREAD_CPUTIME: CInt = 139.toCInt()

public val SC_MONOTONIC_CLOCK: CInt = 149.toCInt()

public val SC_READER_WRITER_LOCKS: CInt = 153.toCInt()

public val SC_SPIN_LOCKS: CInt = 154.toCInt()

public val SC_REGEXP: CInt = 155.toCInt()

public val SC_SHELL: CInt = 157.toCInt()

public val SC_SPAWN: CInt = 159.toCInt()

public val SC_SPORADIC_SERVER: CInt = 160.toCInt()

public val SC_THREAD_SPORADIC_SERVER: CInt = 161.toCInt()

public val SC_TIMEOUTS: CInt = 164.toCInt()

public val SC_TYPED_MEMORY_OBJECTS: CInt = 165.toCInt()

public val SC_2_PBS: CInt = 168.toCInt()

public val SC_2_PBS_ACCOUNTING: CInt = 169.toCInt()

public val SC_2_PBS_LOCATE: CInt = 170.toCInt()

public val SC_2_PBS_MESSAGE: CInt = 171.toCInt()

public val SC_2_PBS_TRACK: CInt = 172.toCInt()

public val SC_SYMLOOP_MAX: CInt = 173.toCInt()

public val SC_STREAMS: CInt = 174.toCInt()

public val SC_2_PBS_CHECKPOINT: CInt = 175.toCInt()

public val SC_V6_ILP32_OFF32: CInt = 176.toCInt()

public val SC_V6_ILP32_OFFBIG: CInt = 177.toCInt()

public val SC_V6_LP64_OFF64: CInt = 178.toCInt()

public val SC_V6_LPBIG_OFFBIG: CInt = 179.toCInt()

public val SC_HOST_NAME_MAX: CInt = 180.toCInt()

public val SC_TRACE: CInt = 181.toCInt()

public val SC_TRACE_EVENT_FILTER: CInt = 182.toCInt()

public val SC_TRACE_INHERIT: CInt = 183.toCInt()

public val SC_TRACE_LOG: CInt = 184.toCInt()

public val SC_IPV6: CInt = 235.toCInt()

public val SC_RAW_SOCKETS: CInt = 236.toCInt()

public val SC_V7_ILP32_OFF32: CInt = 237.toCInt()

public val SC_V7_ILP32_OFFBIG: CInt = 238.toCInt()

public val SC_V7_LP64_OFF64: CInt = 239.toCInt()

public val SC_V7_LPBIG_OFFBIG: CInt = 240.toCInt()

public val SC_SS_REPL_MAX: CInt = 241.toCInt()

public val SC_TRACE_EVENT_NAME_MAX: CInt = 242.toCInt()

public val SC_TRACE_NAME_MAX: CInt = 243.toCInt()

public val SC_TRACE_SYS_MAX: CInt = 244.toCInt()

public val SC_TRACE_USER_EVENT_MAX: CInt = 245.toCInt()

public val SC_XOPEN_STREAMS: CInt = 246.toCInt()

public val SC_THREAD_ROBUST_PRIO_INHERIT: CInt = 247.toCInt()

public val SC_THREAD_ROBUST_PRIO_PROTECT: CInt = 248.toCInt()

public val CS_PATH: CInt = 0.toCInt()

public val CS_POSIX_V6_WIDTH_RESTRICTED_ENVS: CInt = 1.toCInt()

public val CS_POSIX_V5_WIDTH_RESTRICTED_ENVS: CInt = 4.toCInt()

public val CS_POSIX_V7_WIDTH_RESTRICTED_ENVS: CInt = 5.toCInt()

public val CS_POSIX_V6_ILP32_OFF32_CFLAGS: CInt = 1116.toCInt()

public val CS_POSIX_V6_ILP32_OFF32_LDFLAGS: CInt = 1117.toCInt()

public val CS_POSIX_V6_ILP32_OFF32_LIBS: CInt = 1118.toCInt()

public val CS_POSIX_V6_ILP32_OFF32_LINTFLAGS: CInt = 1119.toCInt()

public val CS_POSIX_V6_ILP32_OFFBIG_CFLAGS: CInt = 1120.toCInt()

public val CS_POSIX_V6_ILP32_OFFBIG_LDFLAGS: CInt = 1121.toCInt()

public val CS_POSIX_V6_ILP32_OFFBIG_LIBS: CInt = 1122.toCInt()

public val CS_POSIX_V6_ILP32_OFFBIG_LINTFLAGS: CInt = 1123.toCInt()

public val CS_POSIX_V6_LP64_OFF64_CFLAGS: CInt = 1124.toCInt()

public val CS_POSIX_V6_LP64_OFF64_LDFLAGS: CInt = 1125.toCInt()

public val CS_POSIX_V6_LP64_OFF64_LIBS: CInt = 1126.toCInt()

public val CS_POSIX_V6_LP64_OFF64_LINTFLAGS: CInt = 1127.toCInt()

public val CS_POSIX_V6_LPBIG_OFFBIG_CFLAGS: CInt = 1128.toCInt()

public val CS_POSIX_V6_LPBIG_OFFBIG_LDFLAGS: CInt = 1129.toCInt()

public val CS_POSIX_V6_LPBIG_OFFBIG_LIBS: CInt = 1130.toCInt()

public val CS_POSIX_V6_LPBIG_OFFBIG_LINTFLAGS: CInt = 1131.toCInt()

public val CS_POSIX_V7_ILP32_OFF32_CFLAGS: CInt = 1132.toCInt()

public val CS_POSIX_V7_ILP32_OFF32_LDFLAGS: CInt = 1133.toCInt()

public val CS_POSIX_V7_ILP32_OFF32_LIBS: CInt = 1134.toCInt()

public val CS_POSIX_V7_ILP32_OFF32_LINTFLAGS: CInt = 1135.toCInt()

public val CS_POSIX_V7_ILP32_OFFBIG_CFLAGS: CInt = 1136.toCInt()

public val CS_POSIX_V7_ILP32_OFFBIG_LDFLAGS: CInt = 1137.toCInt()

public val CS_POSIX_V7_ILP32_OFFBIG_LIBS: CInt = 1138.toCInt()

public val CS_POSIX_V7_ILP32_OFFBIG_LINTFLAGS: CInt = 1139.toCInt()

public val CS_POSIX_V7_LP64_OFF64_CFLAGS: CInt = 1140.toCInt()

public val CS_POSIX_V7_LP64_OFF64_LDFLAGS: CInt = 1141.toCInt()

public val CS_POSIX_V7_LP64_OFF64_LIBS: CInt = 1142.toCInt()

public val CS_POSIX_V7_LP64_OFF64_LINTFLAGS: CInt = 1143.toCInt()

public val CS_POSIX_V7_LPBIG_OFFBIG_CFLAGS: CInt = 1144.toCInt()

public val CS_POSIX_V7_LPBIG_OFFBIG_LDFLAGS: CInt = 1145.toCInt()

public val CS_POSIX_V7_LPBIG_OFFBIG_LIBS: CInt = 1146.toCInt()

public val CS_POSIX_V7_LPBIG_OFFBIG_LINTFLAGS: CInt = 1147.toCInt()

public val RLIM_SAVED_MAX: RlimT = RLIM_INFINITY.toULong()

public val RLIM_SAVED_CUR: RlimT = RLIM_INFINITY.toULong()

// elf.h - Fields in the eIdent array.
public val EI_NIDENT: Usize = 16u.toUsize()

public val EI_MAG0: Usize = 0u.toUsize()

public val ELFMAG0: UByte = 0x7fu.toUByte()

public val EI_MAG1: Usize = 1u.toUsize()

public val ELFMAG1: UByte = 69u.toUByte()

public val EI_MAG2: Usize = 2u.toUsize()

public val ELFMAG2: UByte = 76u.toUByte()

public val EI_MAG3: Usize = 3u.toUsize()

public val ELFMAG3: UByte = 70u.toUByte()

public val SELFMAG: Usize = 4u.toUsize()

public val EI_CLASS: Usize = 4u.toUsize()

public val ELFCLASSNONE: UByte = 0u.toUByte()

public val ELFCLASS32: UByte = 1u.toUByte()

public val ELFCLASS64: UByte = 2u.toUByte()

public val ELFCLASSNUM: Usize = 3u.toUsize()

public val EI_DATA: Usize = 5u.toUsize()

public val ELFDATANONE: UByte = 0u.toUByte()

public val ELFDATA2LSB: UByte = 1u.toUByte()

public val ELFDATA2MSB: UByte = 2u.toUByte()

public val ELFDATANUM: Usize = 3u.toUsize()

public val EI_VERSION: Usize = 6u.toUsize()

public val EI_OSABI: Usize = 7u.toUsize()

public val ELFOSABI_NONE: UByte = 0u.toUByte()

public val ELFOSABI_SYSV: UByte = 0u.toUByte()

public val ELFOSABI_HPUX: UByte = 1u.toUByte()

public val ELFOSABI_NETBSD: UByte = 2u.toUByte()

public val ELFOSABI_GNU: UByte = 3u.toUByte()

public val ELFOSABI_LINUX: UByte = ELFOSABI_GNU

public val ELFOSABI_SOLARIS: UByte = 6u.toUByte()

public val ELFOSABI_AIX: UByte = 7u.toUByte()

public val ELFOSABI_IRIX: UByte = 8u.toUByte()

public val ELFOSABI_FREEBSD: UByte = 9u.toUByte()

public val ELFOSABI_TRU64: UByte = 10u.toUByte()

public val ELFOSABI_MODESTO: UByte = 11u.toUByte()

public val ELFOSABI_OPENBSD: UByte = 12u.toUByte()

public val ELFOSABI_ARM: UByte = 97u.toUByte()

public val ELFOSABI_STANDALONE: UByte = 255u.toUByte()

public val EI_ABIVERSION: Usize = 8u.toUsize()

public val EI_PAD: Usize = 9u.toUsize()

// elf.h - Legal values for eType (object file type).
public val ET_NONE: UShort = 0u.toUShort()

public val ET_REL: UShort = 1u.toUShort()

public val ET_EXEC: UShort = 2u.toUShort()

public val ET_DYN: UShort = 3u.toUShort()

public val ET_CORE: UShort = 4u.toUShort()

public val ET_NUM: UShort = 5u.toUShort()

public val ET_LOOS: UShort = 0xfe00u.toUShort()

public val ET_HIOS: UShort = 0xfeffu.toUShort()

public val ET_LOPROC: UShort = 0xff00u.toUShort()

public val ET_HIPROC: UShort = 0xffffu.toUShort()

// elf.h - Legal values for eMachine (architecture).
public val EM_NONE: UShort = 0u.toUShort()

public val EM_M32: UShort = 1u.toUShort()

public val EM_SPARC: UShort = 2u.toUShort()

public val EM_386: UShort = 3u.toUShort()

public val EM_68K: UShort = 4u.toUShort()

public val EM_88K: UShort = 5u.toUShort()

public val EM_860: UShort = 7u.toUShort()

public val EM_MIPS: UShort = 8u.toUShort()

public val EM_S370: UShort = 9u.toUShort()

public val EM_MIPS_RS3_LE: UShort = 10u.toUShort()

public val EM_PARISC: UShort = 15u.toUShort()

public val EM_VPP500: UShort = 17u.toUShort()

public val EM_SPARC32PLUS: UShort = 18u.toUShort()

public val EM_960: UShort = 19u.toUShort()

public val EM_PPC: UShort = 20u.toUShort()

public val EM_PPC64: UShort = 21u.toUShort()

public val EM_S390: UShort = 22u.toUShort()

public val EM_V800: UShort = 36u.toUShort()

public val EM_FR20: UShort = 37u.toUShort()

public val EM_RH32: UShort = 38u.toUShort()

public val EM_RCE: UShort = 39u.toUShort()

public val EM_ARM: UShort = 40u.toUShort()

public val EM_FAKE_ALPHA: UShort = 41u.toUShort()

public val EM_SH: UShort = 42u.toUShort()

public val EM_SPARCV9: UShort = 43u.toUShort()

public val EM_TRICORE: UShort = 44u.toUShort()

public val EM_ARC: UShort = 45u.toUShort()

public val EM_H8_300: UShort = 46u.toUShort()

public val EM_H8_300H: UShort = 47u.toUShort()

public val EM_H8S: UShort = 48u.toUShort()

public val EM_H8_500: UShort = 49u.toUShort()

public val EM_IA_64: UShort = 50u.toUShort()

public val EM_MIPS_X: UShort = 51u.toUShort()

public val EM_COLDFIRE: UShort = 52u.toUShort()

public val EM_68HC12: UShort = 53u.toUShort()

public val EM_MMA: UShort = 54u.toUShort()

public val EM_PCP: UShort = 55u.toUShort()

public val EM_NCPU: UShort = 56u.toUShort()

public val EM_NDR1: UShort = 57u.toUShort()

public val EM_STARCORE: UShort = 58u.toUShort()

public val EM_ME16: UShort = 59u.toUShort()

public val EM_ST100: UShort = 60u.toUShort()

public val EM_TINYJ: UShort = 61u.toUShort()

public val EM_X86_64: UShort = 62u.toUShort()

public val EM_PDSP: UShort = 63u.toUShort()

public val EM_FX66: UShort = 66u.toUShort()

public val EM_ST9PLUS: UShort = 67u.toUShort()

public val EM_ST7: UShort = 68u.toUShort()

public val EM_68HC16: UShort = 69u.toUShort()

public val EM_68HC11: UShort = 70u.toUShort()

public val EM_68HC08: UShort = 71u.toUShort()

public val EM_68HC05: UShort = 72u.toUShort()

public val EM_SVX: UShort = 73u.toUShort()

public val EM_ST19: UShort = 74u.toUShort()

public val EM_VAX: UShort = 75u.toUShort()

public val EM_CRIS: UShort = 76u.toUShort()

public val EM_JAVELIN: UShort = 77u.toUShort()

public val EM_FIREPATH: UShort = 78u.toUShort()

public val EM_ZSP: UShort = 79u.toUShort()

public val EM_MMIX: UShort = 80u.toUShort()

public val EM_HUANY: UShort = 81u.toUShort()

public val EM_PRISM: UShort = 82u.toUShort()

public val EM_AVR: UShort = 83u.toUShort()

public val EM_FR30: UShort = 84u.toUShort()

public val EM_D10V: UShort = 85u.toUShort()

public val EM_D30V: UShort = 86u.toUShort()

public val EM_V850: UShort = 87u.toUShort()

public val EM_M32R: UShort = 88u.toUShort()

public val EM_MN10300: UShort = 89u.toUShort()

public val EM_MN10200: UShort = 90u.toUShort()

public val EM_PJ: UShort = 91u.toUShort()

public val EM_OPENRISC: UShort = 92u.toUShort()

public val EM_ARC_A5: UShort = 93u.toUShort()

public val EM_XTENSA: UShort = 94u.toUShort()

public val EM_AARCH64: UShort = 183u.toUShort()

public val EM_TILEPRO: UShort = 188u.toUShort()

public val EM_TILEGX: UShort = 191u.toUShort()

public val EM_RISCV: UShort = 243u.toUShort()

public val EM_ALPHA: UShort = 0x9026u.toUShort()

// elf.h - Legal values for eVersion (version).
public val EV_NONE: UInt = 0u

public val EV_CURRENT: UInt = 1u

public val EV_NUM: UInt = 2u

// elf.h - Legal values for pType (segment type).
public val PT_NULL: UInt = 0u

public val PT_LOAD: UInt = 1u

public val PT_DYNAMIC: UInt = 2u

public val PT_INTERP: UInt = 3u

public val PT_NOTE: UInt = 4u

public val PT_SHLIB: UInt = 5u

public val PT_PHDR: UInt = 6u

public val PT_TLS: UInt = 7u

public val PT_NUM: UInt = 8u

public val PT_LOOS: UInt = 0x60000000u

public val PT_GNU_EH_FRAME: UInt = 0x6474e550u

public val PT_GNU_STACK: UInt = 0x6474e551u

public val PT_GNU_RELRO: UInt = 0x6474e552u

public val PT_LOSUNW: UInt = 0x6ffffffau

public val PT_SUNWBSS: UInt = 0x6ffffffau

public val PT_SUNWSTACK: UInt = 0x6ffffffbu

public val PT_HISUNW: UInt = 0x6fffffffu

public val PT_HIOS: UInt = 0x6fffffffu

public val PT_LOPROC: UInt = 0x70000000u

public val PT_HIPROC: UInt = 0x7fffffffu

// Legal values for pFlags (segment flags).
public val PF_X: UInt = 1u shl 0

public val PF_W: UInt = 1u shl 1

public val PF_R: UInt = 1u shl 2

public val PF_MASKOS: UInt = 0x0ff00000u

public val PF_MASKPROC: UInt = 0xf0000000u

// elf.h - Legal values for aType (entry type).
public val AT_NULL: CUlong = 0u.toCUlong()

public val AT_IGNORE: CUlong = 1u.toCUlong()

public val AT_EXECFD: CUlong = 2u.toCUlong()

public val AT_PHDR: CUlong = 3u.toCUlong()

public val AT_PHENT: CUlong = 4u.toCUlong()

public val AT_PHNUM: CUlong = 5u.toCUlong()

public val AT_PAGESZ: CUlong = 6u.toCUlong()

public val AT_BASE: CUlong = 7u.toCUlong()

public val AT_FLAGS: CUlong = 8u.toCUlong()

public val AT_ENTRY: CUlong = 9u.toCUlong()

public val AT_NOTELF: CUlong = 10u.toCUlong()

public val AT_UID: CUlong = 11u.toCUlong()

public val AT_EUID: CUlong = 12u.toCUlong()

public val AT_GID: CUlong = 13u.toCUlong()

public val AT_EGID: CUlong = 14u.toCUlong()

public val AT_PLATFORM: CUlong = 15u.toCUlong()

public val AT_HWCAP: CUlong = 16u.toCUlong()

public val AT_CLKTCK: CUlong = 17u.toCUlong()

public val AT_SECURE: CUlong = 23u.toCUlong()

public val AT_BASE_PLATFORM: CUlong = 24u.toCUlong()

public val AT_RANDOM: CUlong = 25u.toCUlong()

public val AT_HWCAP2: CUlong = 26u.toCUlong()

public val AT_HWCAP3: CUlong = 29u.toCUlong()

public val AT_HWCAP4: CUlong = 30u.toCUlong()

public val AT_EXECFN: CUlong = 31u.toCUlong()

// defined in arch/<arch>/include/uapi/asm/auxvec.h but has the same value
// wherever it is defined.
public val AT_SYSINFO_EHDR: CUlong = 33u.toCUlong()

public val AT_MINSIGSTKSZ: CUlong = 51u.toCUlong()

public val GLOB_ERR: CInt = 1.toCInt() shl 0

public val GLOB_MARK: CInt = 1.toCInt() shl 1

public val GLOB_NOSORT: CInt = 1.toCInt() shl 2

public val GLOB_DOOFFS: CInt = 1.toCInt() shl 3

public val GLOB_NOCHECK: CInt = 1.toCInt() shl 4

public val GLOB_APPEND: CInt = 1.toCInt() shl 5

public val GLOB_NOESCAPE: CInt = 1.toCInt() shl 6

public val GLOB_NOSPACE: CInt = 1.toCInt()

public val GLOB_ABORTED: CInt = 2.toCInt()

public val GLOB_NOMATCH: CInt = 3.toCInt()

public val POSIX_MADV_NORMAL: CInt = 0.toCInt()

public val POSIX_MADV_RANDOM: CInt = 1.toCInt()

public val POSIX_MADV_SEQUENTIAL: CInt = 2.toCInt()

public val POSIX_MADV_WILLNEED: CInt = 3.toCInt()

public val POSIX_MADV_DONTNEED: CInt = 4.toCInt()

public val S_IEXEC: ModeT = 64u

public val S_IWRITE: ModeT = 128u

public val S_IREAD: ModeT = 256u

public val F_LOCK: CInt = 1.toCInt()

public val F_TEST: CInt = 3.toCInt()

public val F_TLOCK: CInt = 2.toCInt()

public val F_ULOCK: CInt = 0.toCInt()

public val ST_RDONLY: CUlong = 1u.toCUlong()

public val ST_NOSUID: CUlong = 2u.toCUlong()

public val ST_NODEV: CUlong = 4u.toCUlong()

public val ST_NOEXEC: CUlong = 8u.toCUlong()

public val ST_SYNCHRONOUS: CUlong = 16u.toCUlong()

public val ST_MANDLOCK: CUlong = 64u.toCUlong()

public val ST_WRITE: CUlong = 128u.toCUlong()

public val ST_APPEND: CUlong = 256u.toCUlong()

public val ST_IMMUTABLE: CUlong = 512u.toCUlong()

public val ST_NOATIME: CUlong = 1024u.toCUlong()

public val ST_NODIRATIME: CUlong = 2048u.toCUlong()

public val RTLD_NEXT: MutPtr = MutPtr((-1L))

public val RTLD_NODELETE: CInt = 0x1000.toCInt()

public val RTLD_NOW: CInt = 0x2.toCInt()

public val AT_EACCESS: CInt = 0x200.toCInt()

public val PTHREAD_BARRIER_SERIAL_THREAD: CInt = -1.toCInt()

public val PTHREAD_ONCE_INIT: PthreadOnceT = 0.toCInt()

public val PTHREAD_MUTEX_NORMAL: CInt = 0.toCInt()

public val PTHREAD_MUTEX_RECURSIVE: CInt = 1.toCInt()

public val PTHREAD_MUTEX_ERRORCHECK: CInt = 2.toCInt()

public val PTHREAD_MUTEX_DEFAULT: CInt = PTHREAD_MUTEX_NORMAL

public val PTHREAD_MUTEX_STALLED: CInt = 0.toCInt()

public val PTHREAD_MUTEX_ROBUST: CInt = 1.toCInt()

public val PTHREAD_PRIO_NONE: CInt = 0.toCInt()

public val PTHREAD_PRIO_INHERIT: CInt = 1.toCInt()

public val PTHREAD_PRIO_PROTECT: CInt = 2.toCInt()

public val PTHREAD_PROCESS_PRIVATE: CInt = 0.toCInt()

public val PTHREAD_PROCESS_SHARED: CInt = 1.toCInt()

public val PTHREAD_INHERIT_SCHED: CInt = 0.toCInt()

public val PTHREAD_EXPLICIT_SCHED: CInt = 1.toCInt()

public val SIZEOF_PTHREAD_COND_T: Usize = 48u.toUsize()

// netinet/in.h
// NOTE: These are in addition to the constants defined in src/unix/mod.rs
public val IPPROTO_MAX: CInt = 256.toCInt()

// System V IPC
public val IPC_PRIVATE: KeyT = 0.toCInt()

public val IPC_CREAT: CInt = 512.toCInt()

public val IPC_EXCL: CInt = 1024.toCInt()

public val IPC_NOWAIT: CInt = 2048.toCInt()

public val IPC_RMID: CInt = 0.toCInt()

public val IPC_SET: CInt = 1.toCInt()

public val IPC_STAT: CInt =
    (
        if (false) {
            0x102.toCInt()
        } else {
            2.toCInt()
        }
    ).toCInt()

public val IPC_INFO: CInt = 3.toCInt()

public val SHM_R: CInt = 256.toCInt()

public val SHM_W: CInt = 128.toCInt()

public val SHM_RDONLY: CInt = 4096.toCInt()

public val SHM_RND: CInt = 8192.toCInt()

public val SHM_REMAP: CInt = 16384.toCInt()

public val SHM_LOCK: CInt = 11.toCInt()

public val SHM_UNLOCK: CInt = 12.toCInt()

public val SHM_HUGETLB: CInt = 2048.toCInt()

public val SHM_NORESERVE: CInt = 4096.toCInt()

public val LOG_NFACILITIES: CInt = 24.toCInt()

public val AI_PASSIVE: CInt = 0x0001.toCInt()

public val AI_CANONNAME: CInt = 0x0002.toCInt()

public val AI_NUMERICHOST: CInt = 0x0004.toCInt()

public val AI_V4MAPPED: CInt = 0x0008.toCInt()

public val AI_ALL: CInt = 0x0010.toCInt()

public val AI_ADDRCONFIG: CInt = 0x0020.toCInt()

public val AI_NUMERICSERV: CInt = 0x0400.toCInt()

public val EAI_BADFLAGS: CInt = -1.toCInt()

public val EAI_NONAME: CInt = -2.toCInt()

public val EAI_AGAIN: CInt = -3.toCInt()

public val EAI_FAIL: CInt = -4.toCInt()

public val EAI_NODATA: CInt = -5.toCInt()

public val EAI_FAMILY: CInt = -6.toCInt()

public val EAI_SOCKTYPE: CInt = -7.toCInt()

public val EAI_SERVICE: CInt = -8.toCInt()

public val EAI_MEMORY: CInt = -10.toCInt()

public val EAI_SYSTEM: CInt = -11.toCInt()

public val EAI_OVERFLOW: CInt = -12.toCInt()

public val NI_NUMERICHOST: CInt = 1.toCInt()

public val NI_NUMERICSERV: CInt = 2.toCInt()

public val NI_NOFQDN: CInt = 4.toCInt()

public val NI_NAMEREQD: CInt = 8.toCInt()

public val NI_DGRAM: CInt = 16.toCInt()

public val NI_IDN: CInt = 32.toCInt()

public val AIO_CANCELED: CInt = 0.toCInt()

public val AIO_NOTCANCELED: CInt = 1.toCInt()

public val AIO_ALLDONE: CInt = 2.toCInt()

public val LIO_READ: CInt = 0.toCInt()

public val LIO_WRITE: CInt = 1.toCInt()

public val LIO_NOP: CInt = 2.toCInt()

public val LIO_WAIT: CInt = 0.toCInt()

public val LIO_NOWAIT: CInt = 1.toCInt()

public val RUSAGE_THREAD: CInt = 1.toCInt()

public val MSG_COPY: CInt = 16384.toCInt()

public val SHM_EXEC: CInt = 32768.toCInt()

public val IPV6_MULTICAST_ALL: CInt = 29.toCInt()

public val IPV6_ROUTER_ALERT_ISOLATE: CInt = 30.toCInt()

public val PACKET_MR_UNICAST: CInt = 3.toCInt()

public val PTRACE_EVENT_STOP: CInt = 128.toCInt()

public val UDP_SEGMENT: CInt = 103.toCInt()

public val UDP_GRO: CInt = 104.toCInt()

public val PR_SET_PDEATHSIG: CInt = 1.toCInt()

public val PR_GET_PDEATHSIG: CInt = 2.toCInt()

public val PR_GET_DUMPABLE: CInt = 3.toCInt()

public val PR_SET_DUMPABLE: CInt = 4.toCInt()

public val PR_GET_UNALIGN: CInt = 5.toCInt()

public val PR_SET_UNALIGN: CInt = 6.toCInt()

public val PR_UNALIGN_NOPRINT: CInt = 1.toCInt()

public val PR_UNALIGN_SIGBUS: CInt = 2.toCInt()

public val PR_GET_KEEPCAPS: CInt = 7.toCInt()

public val PR_SET_KEEPCAPS: CInt = 8.toCInt()

public val PR_GET_FPEMU: CInt = 9.toCInt()

public val PR_SET_FPEMU: CInt = 10.toCInt()

public val PR_FPEMU_NOPRINT: CInt = 1.toCInt()

public val PR_FPEMU_SIGFPE: CInt = 2.toCInt()

public val PR_GET_FPEXC: CInt = 11.toCInt()

public val PR_SET_FPEXC: CInt = 12.toCInt()

public val PR_FP_EXC_SW_ENABLE: CInt = 0x80.toCInt()

public val PR_FP_EXC_DIV: CInt = 0x010000.toCInt()

public val PR_FP_EXC_OVF: CInt = 0x020000.toCInt()

public val PR_FP_EXC_UND: CInt = 0x040000.toCInt()

public val PR_FP_EXC_RES: CInt = 0x080000.toCInt()

public val PR_FP_EXC_INV: CInt = 0x100000.toCInt()

public val PR_FP_EXC_DISABLED: CInt = 0.toCInt()

public val PR_FP_EXC_NONRECOV: CInt = 1.toCInt()

public val PR_FP_EXC_ASYNC: CInt = 2.toCInt()

public val PR_FP_EXC_PRECISE: CInt = 3.toCInt()

public val PR_GET_TIMING: CInt = 13.toCInt()

public val PR_SET_TIMING: CInt = 14.toCInt()

public val PR_TIMING_STATISTICAL: CInt = 0.toCInt()

public val PR_TIMING_TIMESTAMP: CInt = 1.toCInt()

public val PR_SET_NAME: CInt = 15.toCInt()

public val PR_GET_NAME: CInt = 16.toCInt()

public val PR_GET_ENDIAN: CInt = 19.toCInt()

public val PR_SET_ENDIAN: CInt = 20.toCInt()

public val PR_ENDIAN_BIG: CInt = 0.toCInt()

public val PR_ENDIAN_LITTLE: CInt = 1.toCInt()

public val PR_ENDIAN_PPC_LITTLE: CInt = 2.toCInt()

public val PR_GET_SECCOMP: CInt = 21.toCInt()

public val PR_SET_SECCOMP: CInt = 22.toCInt()

public val PR_CAPBSET_READ: CInt = 23.toCInt()

public val PR_CAPBSET_DROP: CInt = 24.toCInt()

public val PR_GET_TSC: CInt = 25.toCInt()

public val PR_SET_TSC: CInt = 26.toCInt()

public val PR_TSC_ENABLE: CInt = 1.toCInt()

public val PR_TSC_SIGSEGV: CInt = 2.toCInt()

public val PR_GET_SECUREBITS: CInt = 27.toCInt()

public val PR_SET_SECUREBITS: CInt = 28.toCInt()

public val PR_SET_TIMERSLACK: CInt = 29.toCInt()

public val PR_GET_TIMERSLACK: CInt = 30.toCInt()

public val PR_TASK_PERF_EVENTS_DISABLE: CInt = 31.toCInt()

public val PR_TASK_PERF_EVENTS_ENABLE: CInt = 32.toCInt()

public val PR_MCE_KILL: CInt = 33.toCInt()

public val PR_MCE_KILL_CLEAR: CInt = 0.toCInt()

public val PR_MCE_KILL_SET: CInt = 1.toCInt()

public val PR_MCE_KILL_LATE: CInt = 0.toCInt()

public val PR_MCE_KILL_EARLY: CInt = 1.toCInt()

public val PR_MCE_KILL_DEFAULT: CInt = 2.toCInt()

public val PR_MCE_KILL_GET: CInt = 34.toCInt()

public val PR_SET_MM: CInt = 35.toCInt()

public val PR_SET_MM_START_CODE: CInt = 1.toCInt()

public val PR_SET_MM_END_CODE: CInt = 2.toCInt()

public val PR_SET_MM_START_DATA: CInt = 3.toCInt()

public val PR_SET_MM_END_DATA: CInt = 4.toCInt()

public val PR_SET_MM_START_STACK: CInt = 5.toCInt()

public val PR_SET_MM_START_BRK: CInt = 6.toCInt()

public val PR_SET_MM_BRK: CInt = 7.toCInt()

public val PR_SET_MM_ARG_START: CInt = 8.toCInt()

public val PR_SET_MM_ARG_END: CInt = 9.toCInt()

public val PR_SET_MM_ENV_START: CInt = 10.toCInt()

public val PR_SET_MM_ENV_END: CInt = 11.toCInt()

public val PR_SET_MM_AUXV: CInt = 12.toCInt()

public val PR_SET_MM_EXE_FILE: CInt = 13.toCInt()

public val PR_SET_MM_MAP: CInt = 14.toCInt()

public val PR_SET_MM_MAP_SIZE: CInt = 15.toCInt()

public val PR_SET_PTRACER: CInt = 0x59616d61.toCInt()

public val PR_SET_PTRACER_ANY: CUlong = 0xffffffffffffffffuL.toCUlong()

public val PR_SET_CHILD_SUBREAPER: CInt = 36.toCInt()

public val PR_GET_CHILD_SUBREAPER: CInt = 37.toCInt()

public val PR_SET_NO_NEW_PRIVS: CInt = 38.toCInt()

public val PR_GET_NO_NEW_PRIVS: CInt = 39.toCInt()

public val PR_GET_TID_ADDRESS: CInt = 40.toCInt()

public val PR_SET_THP_DISABLE: CInt = 41.toCInt()

public val PR_GET_THP_DISABLE: CInt = 42.toCInt()

public val PR_MPX_ENABLE_MANAGEMENT: CInt = 43.toCInt()

public val PR_MPX_DISABLE_MANAGEMENT: CInt = 44.toCInt()

public val PR_SET_FP_MODE: CInt = 45.toCInt()

public val PR_GET_FP_MODE: CInt = 46.toCInt()

public val PR_FP_MODE_FR: CInt = 1.toCInt() shl 0

public val PR_FP_MODE_FRE: CInt = 1.toCInt() shl 1

public val PR_CAP_AMBIENT: CInt = 47.toCInt()

public val PR_CAP_AMBIENT_IS_SET: CInt = 1.toCInt()

public val PR_CAP_AMBIENT_RAISE: CInt = 2.toCInt()

public val PR_CAP_AMBIENT_LOWER: CInt = 3.toCInt()

public val PR_CAP_AMBIENT_CLEAR_ALL: CInt = 4.toCInt()

public val PR_SET_VMA: CInt = 0x53564d41.toCInt()

public val PR_SET_VMA_ANON_NAME: CInt = 0.toCInt()

public val PR_SCHED_CORE: CInt = 62.toCInt()

public val PR_SCHED_CORE_GET: CInt = 0.toCInt()

public val PR_SCHED_CORE_CREATE: CInt = 1.toCInt()

public val PR_SCHED_CORE_SHARE_TO: CInt = 2.toCInt()

public val PR_SCHED_CORE_SHARE_FROM: CInt = 3.toCInt()

public val PR_SCHED_CORE_MAX: CInt = 4.toCInt()

public val PR_SCHED_CORE_SCOPE_THREAD: CInt = 0.toCInt()

public val PR_SCHED_CORE_SCOPE_THREAD_GROUP: CInt = 1.toCInt()

public val PR_SCHED_CORE_SCOPE_PROCESS_GROUP: CInt = 2.toCInt()

public val ITIMER_REAL: CInt = 0.toCInt()

public val ITIMER_VIRTUAL: CInt = 1.toCInt()

public val ITIMER_PROF: CInt = 2.toCInt()

public val POSIX_VDISABLE: CcT = 0u.toCUchar()

public val IPV6_RTHDR_LOOSE: CInt = 0.toCInt()

public val IPV6_RTHDR_STRICT: CInt = 1.toCInt()

public val IUTF8: TcflagT = 0x00004000u.toCUint()

public val CMSPAR: TcflagT = 1073741824u.toCUint()

public val MFD_CLOEXEC: CUint = 0x0001u.toCUint()

public val MFD_ALLOW_SEALING: CUint = 0x0002u.toCUint()

public val MFD_HUGETLB: CUint = 0x0004u.toCUint()

public val MFD_NOEXEC_SEAL: CUint = 0x0008u.toCUint()

public val MFD_EXEC: CUint = 0x0010u.toCUint()

public val MFD_HUGE_64KB: CUint = 0x40000000u.toCUint()

public val MFD_HUGE_512KB: CUint = 0x4c000000u.toCUint()

public val MFD_HUGE_1MB: CUint = 0x50000000u.toCUint()

public val MFD_HUGE_2MB: CUint = 0x54000000u.toCUint()

public val MFD_HUGE_8MB: CUint = 0x5c000000u.toCUint()

public val MFD_HUGE_16MB: CUint = 0x60000000u.toCUint()

public val MFD_HUGE_32MB: CUint = 0x64000000u.toCUint()

public val MFD_HUGE_256MB: CUint = 0x70000000u.toCUint()

public val MFD_HUGE_512MB: CUint = 0x74000000u.toCUint()

public val MFD_HUGE_1GB: CUint = 0x78000000u.toCUint()

public val MFD_HUGE_2GB: CUint = 0x7c000000u.toCUint()

public val MFD_HUGE_16GB: CUint = 0x88000000u.toCUint()

public val MFD_HUGE_MASK: CUint = 63u.toCUint()

public val MFD_HUGE_SHIFT: CUint = 26u.toCUint()

// linux/ifPacket.h
public val PACKET_HOST: CUchar = 0u.toCUchar()

public val PACKET_BROADCAST: CUchar = 1u.toCUchar()

public val PACKET_MULTICAST: CUchar = 2u.toCUchar()

public val PACKET_OTHERHOST: CUchar = 3u.toCUchar()

public val PACKET_OUTGOING: CUchar = 4u.toCUchar()

public val PACKET_LOOPBACK: CUchar = 5u.toCUchar()

public val PACKET_USER: CUchar = 6u.toCUchar()

public val PACKET_KERNEL: CUchar = 7u.toCUchar()

public val PACKET_ADD_MEMBERSHIP: CInt = 1.toCInt()

public val PACKET_DROP_MEMBERSHIP: CInt = 2.toCInt()

public val PACKET_RECV_OUTPUT: CInt = 3.toCInt()

public val PACKET_RX_RING: CInt = 5.toCInt()

public val PACKET_STATISTICS: CInt = 6.toCInt()

public val PACKET_COPY_THRESH: CInt = 7.toCInt()

public val PACKET_AUXDATA: CInt = 8.toCInt()

public val PACKET_ORIGDEV: CInt = 9.toCInt()

public val PACKET_VERSION: CInt = 10.toCInt()

public val PACKET_HDRLEN: CInt = 11.toCInt()

public val PACKET_RESERVE: CInt = 12.toCInt()

public val PACKET_TX_RING: CInt = 13.toCInt()

public val PACKET_LOSS: CInt = 14.toCInt()

public val PACKET_VNET_HDR: CInt = 15.toCInt()

public val PACKET_TX_TIMESTAMP: CInt = 16.toCInt()

public val PACKET_TIMESTAMP: CInt = 17.toCInt()

public val PACKET_MR_MULTICAST: CInt = 0.toCInt()

public val PACKET_MR_PROMISC: CInt = 1.toCInt()

public val PACKET_MR_ALLMULTI: CInt = 2.toCInt()

public val SIOCADDRT: CUlong = 0x0000890Bu.toCUlong()

public val SIOCDELRT: CUlong = 0x0000890Cu.toCUlong()

public val SIOCGIFNAME: CUlong = 0x00008910u.toCUlong()

public val SIOCSIFLINK: CUlong = 0x00008911u.toCUlong()

public val SIOCGIFCONF: CUlong = 0x00008912u.toCUlong()

public val SIOCGIFFLAGS: CUlong = 0x00008913u.toCUlong()

public val SIOCSIFFLAGS: CUlong = 0x00008914u.toCUlong()

public val SIOCGIFADDR: CUlong = 0x00008915u.toCUlong()

public val SIOCSIFADDR: CUlong = 0x00008916u.toCUlong()

public val SIOCGIFDSTADDR: CUlong = 0x00008917u.toCUlong()

public val SIOCSIFDSTADDR: CUlong = 0x00008918u.toCUlong()

public val SIOCGIFBRDADDR: CUlong = 0x00008919u.toCUlong()

public val SIOCSIFBRDADDR: CUlong = 0x0000891Au.toCUlong()

public val SIOCGIFNETMASK: CUlong = 0x0000891Bu.toCUlong()

public val SIOCSIFNETMASK: CUlong = 0x0000891Cu.toCUlong()

public val SIOCGIFMETRIC: CUlong = 0x0000891Du.toCUlong()

public val SIOCSIFMETRIC: CUlong = 0x0000891Eu.toCUlong()

public val SIOCGIFMEM: CUlong = 0x0000891Fu.toCUlong()

public val SIOCSIFMEM: CUlong = 0x00008920u.toCUlong()

public val SIOCGIFMTU: CUlong = 0x00008921u.toCUlong()

public val SIOCSIFMTU: CUlong = 0x00008922u.toCUlong()

public val SIOCSIFNAME: CUlong = 0x00008923u.toCUlong()

public val SIOCSIFHWADDR: CUlong = 0x00008924u.toCUlong()

public val SIOCGIFENCAP: CUlong = 0x00008925u.toCUlong()

public val SIOCSIFENCAP: CUlong = 0x00008926u.toCUlong()

public val SIOCGIFHWADDR: CUlong = 0x00008927u.toCUlong()

public val SIOCGIFSLAVE: CUlong = 0x00008929u.toCUlong()

public val SIOCSIFSLAVE: CUlong = 0x00008930u.toCUlong()

public val SIOCADDMULTI: CUlong = 0x00008931u.toCUlong()

public val SIOCDELMULTI: CUlong = 0x00008932u.toCUlong()

public val SIOCGIFINDEX: CUlong = 0x00008933u.toCUlong()

public val SIOGIFINDEX: CUlong = SIOCGIFINDEX

public val SIOCSIFPFLAGS: CUlong = 0x00008934u.toCUlong()

public val SIOCGIFPFLAGS: CUlong = 0x00008935u.toCUlong()

public val SIOCDIFADDR: CUlong = 0x00008936u.toCUlong()

public val SIOCSIFHWBROADCAST: CUlong = 0x00008937u.toCUlong()

public val SIOCGIFCOUNT: CUlong = 0x00008938u.toCUlong()

public val SIOCGIFBR: CUlong = 0x00008940u.toCUlong()

public val SIOCSIFBR: CUlong = 0x00008941u.toCUlong()

public val SIOCGIFTXQLEN: CUlong = 0x00008942u.toCUlong()

public val SIOCSIFTXQLEN: CUlong = 0x00008943u.toCUlong()

public val SIOCETHTOOL: CUlong = 0x00008946u.toCUlong()

public val SIOCGMIIPHY: CUlong = 0x00008947u.toCUlong()

public val SIOCGMIIREG: CUlong = 0x00008948u.toCUlong()

public val SIOCSMIIREG: CUlong = 0x00008949u.toCUlong()

public val SIOCWANDEV: CUlong = 0x0000894Au.toCUlong()

public val SIOCOUTQNSD: CUlong = 0x0000894Bu.toCUlong()

public val SIOCGSKNS: CUlong = 0x0000894Cu.toCUlong()

public val SIOCDARP: CUlong = 0x00008953u.toCUlong()

public val SIOCGARP: CUlong = 0x00008954u.toCUlong()

public val SIOCSARP: CUlong = 0x00008955u.toCUlong()

public val SIOCDRARP: CUlong = 0x00008960u.toCUlong()

public val SIOCGRARP: CUlong = 0x00008961u.toCUlong()

public val SIOCSRARP: CUlong = 0x00008962u.toCUlong()

public val SIOCGIFMAP: CUlong = 0x00008970u.toCUlong()

public val SIOCSIFMAP: CUlong = 0x00008971u.toCUlong()

public val IPTOS_TOS_MASK: UByte = 0x1Eu.toUByte()

public val IPTOS_PREC_MASK: UByte = 0xE0u.toUByte()

public val IPTOS_ECN_NOT_ECT: UByte = 0x00u.toUByte()

public val RTF_UP: CUshort = 0x0001u.toCUshort()

public val RTF_GATEWAY: CUshort = 0x0002u.toCUshort()

public val RTF_HOST: CUshort = 0x0004u.toCUshort()

public val RTF_REINSTATE: CUshort = 0x0008u.toCUshort()

public val RTF_DYNAMIC: CUshort = 0x0010u.toCUshort()

public val RTF_MODIFIED: CUshort = 0x0020u.toCUshort()

public val RTF_MTU: CUshort = 0x0040u.toCUshort()

public val RTF_MSS: CUshort = RTF_MTU

public val RTF_WINDOW: CUshort = 0x0080u.toCUshort()

public val RTF_IRTT: CUshort = 0x0100u.toCUshort()

public val RTF_REJECT: CUshort = 0x0200u.toCUshort()

public val RTF_STATIC: CUshort = 0x0400u.toCUshort()

public val RTF_XRESOLVE: CUshort = 0x0800u.toCUshort()

public val RTF_NOFORWARD: CUshort = 0x1000u.toCUshort()

public val RTF_THROW: CUshort = 0x2000u.toCUshort()

public val RTF_NOPMTUDISC: CUshort = 0x4000u.toCUshort()

public val RTF_DEFAULT: UInt = 0x00010000u

public val RTF_ALLONLINK: UInt = 0x00020000u

public val RTF_ADDRCONF: UInt = 0x00040000u

public val RTF_LINKRT: UInt = 0x00100000u

public val RTF_NONEXTHOP: UInt = 0x00200000u

public val RTF_CACHE: UInt = 0x01000000u

public val RTF_FLOW: UInt = 0x02000000u

public val RTF_POLICY: UInt = 0x04000000u

public val RTCF_VALVE: UInt = 0x00200000u

public val RTCF_MASQ: UInt = 0x00400000u

public val RTCF_NAT: UInt = 0x00800000u

public val RTCF_DOREDIRECT: UInt = 0x01000000u

public val RTCF_LOG: UInt = 0x02000000u

public val RTCF_DIRECTSRC: UInt = 0x04000000u

public val RTF_LOCAL: UInt = 0x80000000u

public val RTF_INTERFACE: UInt = 0x40000000u

public val RTF_MULTICAST: UInt = 0x20000000u

public val RTF_BROADCAST: UInt = 0x10000000u

public val RTF_NAT: UInt = 0x08000000u

public val RTF_ADDRCLASSMASK: UInt = 0xF8000000u

public val RT_CLASS_UNSPEC: UByte = 0u.toUByte()

public val RT_CLASS_DEFAULT: UByte = 253u.toUByte()

public val RT_CLASS_MAIN: UByte = 254u.toUByte()

public val RT_CLASS_LOCAL: UByte = 255u.toUByte()

public val RT_CLASS_MAX: UByte = 255u.toUByte()

public val MAX_ADDR_LEN: Usize = 7u.toUsize()

public val ARPD_UPDATE: CUshort = 0x01u.toCUshort()

public val ARPD_LOOKUP: CUshort = 0x02u.toCUshort()

public val ARPD_FLUSH: CUshort = 0x03u.toCUshort()

public val ATF_MAGIC: CInt = 0x80.toCInt()

// include/uapi/linux/udp.h
public val UDP_CORK: CInt = 1.toCInt()

public val UDP_ENCAP: CInt = 100.toCInt()

public val UDP_NO_CHECK6_TX: CInt = 101.toCInt()

public val UDP_NO_CHECK6_RX: CInt = 102.toCInt()

// include/uapi/asm-generic/mman-common.h
public val MAP_FIXED_NOREPLACE: CInt = 0x100000.toCInt()

public val MLOCK_ONFAULT: CUint = 0x01u.toCUint()

public val REG_EXTENDED: CInt = 1.toCInt()

public val REG_ICASE: CInt = 2.toCInt()

public val REG_NEWLINE: CInt = 4.toCInt()

public val REG_NOSUB: CInt = 8.toCInt()

public val REG_NOTBOL: CInt = 1.toCInt()

public val REG_NOTEOL: CInt = 2.toCInt()

public val REG_ENOSYS: CInt = -1.toCInt()

public val REG_NOMATCH: CInt = 1.toCInt()

public val REG_BADPAT: CInt = 2.toCInt()

public val REG_ECOLLATE: CInt = 3.toCInt()

public val REG_ECTYPE: CInt = 4.toCInt()

public val REG_EESCAPE: CInt = 5.toCInt()

public val REG_ESUBREG: CInt = 6.toCInt()

public val REG_EBRACK: CInt = 7.toCInt()

public val REG_EPAREN: CInt = 8.toCInt()

public val REG_EBRACE: CInt = 9.toCInt()

public val REG_BADBR: CInt = 10.toCInt()

public val REG_ERANGE: CInt = 11.toCInt()

public val REG_ESPACE: CInt = 12.toCInt()

public val REG_BADRPT: CInt = 13.toCInt()

// errno.h
public val EPERM: CInt = 1.toCInt()

public val ENOENT: CInt = 2.toCInt()

public val ESRCH: CInt = 3.toCInt()

public val EINTR: CInt = 4.toCInt()

public val EIO: CInt = 5.toCInt()

public val ENXIO: CInt = 6.toCInt()

public val E2BIG: CInt = 7.toCInt()

public val ENOEXEC: CInt = 8.toCInt()

public val EBADF: CInt = 9.toCInt()

public val ECHILD: CInt = 10.toCInt()

public val EAGAIN: CInt = 11.toCInt()

public val ENOMEM: CInt = 12.toCInt()

public val EACCES: CInt = 13.toCInt()

public val EFAULT: CInt = 14.toCInt()

public val ENOTBLK: CInt = 15.toCInt()

public val EBUSY: CInt = 16.toCInt()

public val EEXIST: CInt = 17.toCInt()

public val EXDEV: CInt = 18.toCInt()

public val ENODEV: CInt = 19.toCInt()

public val ENOTDIR: CInt = 20.toCInt()

public val EISDIR: CInt = 21.toCInt()

public val EINVAL: CInt = 22.toCInt()

public val ENFILE: CInt = 23.toCInt()

public val EMFILE: CInt = 24.toCInt()

public val ENOTTY: CInt = 25.toCInt()

public val ETXTBSY: CInt = 26.toCInt()

public val EFBIG: CInt = 27.toCInt()

public val ENOSPC: CInt = 28.toCInt()

public val ESPIPE: CInt = 29.toCInt()

public val EROFS: CInt = 30.toCInt()

public val EMLINK: CInt = 31.toCInt()

public val EPIPE: CInt = 32.toCInt()

public val EDOM: CInt = 33.toCInt()

public val ERANGE: CInt = 34.toCInt()

public val EWOULDBLOCK: CInt = EAGAIN

public val CSIGNAL: CInt = 0x000000ff.toCInt()

public val SCHED_NORMAL: CInt = 0.toCInt()

public val SCHED_OTHER: CInt = 0.toCInt()

public val SCHED_FIFO: CInt = 1.toCInt()

public val SCHED_RR: CInt = 2.toCInt()

public val SCHED_BATCH: CInt = 3.toCInt()

public val SCHED_IDLE: CInt = 5.toCInt()

public val SCHED_DEADLINE: CInt = 6.toCInt()

public val SCHED_RESET_ON_FORK: CInt = 0x40000000.toCInt()

// elf.h
public val NT_PRSTATUS: CInt = 1.toCInt()

public val NT_PRFPREG: CInt = 2.toCInt()

public val NT_FPREGSET: CInt = 2.toCInt()

public val NT_PRPSINFO: CInt = 3.toCInt()

public val NT_PRXREG: CInt = 4.toCInt()

public val NT_TASKSTRUCT: CInt = 4.toCInt()

public val NT_PLATFORM: CInt = 5.toCInt()

public val NT_AUXV: CInt = 6.toCInt()

public val NT_GWINDOWS: CInt = 7.toCInt()

public val NT_ASRS: CInt = 8.toCInt()

public val NT_PSTATUS: CInt = 10.toCInt()

public val NT_PSINFO: CInt = 13.toCInt()

public val NT_PRCRED: CInt = 14.toCInt()

public val NT_UTSNAME: CInt = 15.toCInt()

public val NT_LWPSTATUS: CInt = 16.toCInt()

public val NT_LWPSINFO: CInt = 17.toCInt()

public val NT_PRFPXREG: CInt = 20.toCInt()

public val MS_NOUSER: CUlong = 0xffffffff80000000uL.toCUlong()

public val RTLD_DEFAULT: MutPtr = MutPtr(0L)

public val SEM_FAILED: MutPtr = MutPtr(0L)

public fun cmsgNxthdr(mhdr: ConstPtr, cmsg: ConstPtr): MutPtr {
    if ((rustDerefPtr<Cmsghdr>(cmsg).cmsgLen) < sizeOf<Cmsghdr>(typeLayoutT = NativeHandleTypeLayout<Cmsghdr>())) {
        return MutPtr(0L)
    }
    // Note(msrv): `.wrappingByteAdd()` stabilized in 1.75
    val nextCmsg = cmsg.cast().wrappingAdd(cmsgAlign(rustDerefPtr<Cmsghdr>(cmsg).cmsgLen), PrimitiveLayouts.U8).cast()
    // In case the addition wrapped. `nextAddr> maxAddr`
    // would otherwise not work as intended.
    if ((nextCmsg.rawAddress.toUsize()) < (cmsg.rawAddress.toUsize())) {
        return MutPtr(0L)
    }
    var maxAddr = (rustDerefPtr<Msghdr>(mhdr).msgControl).rawAddress.toUsize() + rustDerefPtr<Msghdr>(mhdr).msgControllen
    if (false) {
        // musl and some of its descendants do `>= maxAddr`
        // comparisons in the if statement below.
        // https://www.openwall.com/lists/musl/2025/12/27/1
        maxAddr -= 1u
    }
    return if (nextCmsg.rawAddress.toUsize() + sizeOf<Cmsghdr>(typeLayoutT = NativeHandleTypeLayout<Cmsghdr>()) > maxAddr) {
        MutPtr(0L)
    } else {
        MutPtr(nextCmsg.rawAddress, nextCmsg.rawMeta)
    }
}

public fun cpuAllocSize(count: CInt): SizeT {
    val dummy: CpuSetT =
        run {
            val ptr = kmAllocZeroed(maxOf(1L, (CpuSetT.typeLayout()).sizeBytes), maxOf(1L, (CpuSetT.typeLayout()).alignBytes))
            val res = (CpuSetT.typeLayout()).readNative(ptr)
            kmDealloc(ptr, maxOf(1L, (CpuSetT.typeLayout()).sizeBytes), maxOf(1L, (CpuSetT.typeLayout()).alignBytes))
            res
        }
    val sizeInBits = 8u.toUsize() * sizeOfVal(dummy.bits[0])
    return ((count.toUsize() + sizeInBits - 1u) / 8u)
}

public fun cpuZero(cpuset: CpuSetT) {
    for (idx in cpuset.bits.indices) {
        cpuset.bits[idx] = 0uL
    }
}

public fun cpuSet(cpu: Usize, cpuset: CpuSetT) {
    val sizeInBits = 8u.toUsize() * sizeOfVal(cpuset.bits[0])
    // 32, 64 etc
    val (idx, offset) = Pair(cpu / sizeInBits, cpu % sizeInBits)
    cpuset.bits[idx] = cpuset.bits[idx] or (1uL shl offset.toInt())
}

public fun cpuClr(cpu: Usize, cpuset: CpuSetT) {
    val sizeInBits = 8u.toUsize() * sizeOfVal(cpuset.bits[0])
    // 32, 64 etc
    val (idx, offset) = Pair(cpu / sizeInBits, cpu % sizeInBits)
    cpuset.bits[idx] = cpuset.bits[idx] and (1uL shl offset.toInt()).inv()
}

public fun cpuIsset(cpu: Usize, cpuset: CpuSetT): Boolean {
    val sizeInBits = 8u.toUsize() * sizeOfVal(cpuset.bits[0])
    val (idx, offset) = Pair(cpu / sizeInBits, cpu % sizeInBits)
    return 0uL != (cpuset.bits[idx] and (1uL shl offset.toInt()))
}

public fun cpuCountS(size: Usize, cpuset: CpuSetT): CInt {
    var s: UInt = 0u
    val sizeOfMask = sizeOfVal(cpuset.bits[0])
    for (i in ((cpuset.bits).sliceArray(0 until (size / sizeOfMask).toIndex()))) {
        s += i.countOnes()
    }
    return s.toCInt()
}

public fun cpuCount(cpuset: CpuSetT): CInt = cpuCountS(sizeOf<CpuSetT>(typeLayoutT = CpuSetT.typeLayout()), cpuset)

public fun cpuEqual(set1: CpuSetT, set2: CpuSetT): Boolean = set1.bits.contentEquals(set2.bits)

public fun iptosTos(tos: UByte): UByte = tos and IPTOS_TOS_MASK

public fun iptosPrec(tos: UByte): UByte = tos and IPTOS_PREC_MASK

public fun rtTos(tos: UByte): UByte = tos and IPTOS_TOS_MASK

public fun rtAddrclass(flags: UInt): UInt = flags shr 23

public fun rtLocaladdr(flags: UInt): Boolean = (flags and RTF_ADDRCLASSMASK) == (RTF_LOCAL or RTF_INTERFACE)

public fun elf32RSym(value: Elf32Word): Elf32Word = value shr 8

public fun elf32RType(value: Elf32Word): Elf32Word = value and 0xffu

public fun elf32RInfo(sym: Elf32Word, t: Elf32Word): Elf32Word = sym shl (8u + t).toInt() and 0xffu

public fun elf64RSym(value: Elf64Xword): Elf64Xword = value shr 32

public fun elf64RType(value: Elf64Xword): Elf64Xword = value and 0xffffffffuL

public fun elf64RInfo(sym: Elf64Xword, t: Elf64Xword): Elf64Xword = sym shl (32uL + t).toInt()

public fun makedev(major: CUint, minor: CUint): DevT {
    val major1 = major.toULong()
    val minor1 = minor.toULong()
    var dev = 0uL
    dev = dev or ((major1 and 0x00000fffuL) shl 8)
    dev = dev or ((major1 and 0xfffff000uL) shl 32)
    dev = dev or ((minor1 and 0x000000ffuL) shl 0)
    dev = dev or ((minor1 and 0xffffff00uL) shl 12)
    return dev
}

public fun major(dev: DevT): CUint {
    var major = 0uL
    major = major or ((dev and 0x00000000000fff00uL) shr 8)
    major = major or ((dev and 0xfffff00000000000uL) shr 32)
    return major.toCUint()
}

public fun minor(dev: DevT): CUint {
    var minor = 0uL
    minor = minor or ((dev and 0x00000000000000ffuL) shr 0)
    minor = minor or ((dev and 0x00000ffffff00000uL) shr 12)
    return minor.toCUint()
}

public expect fun iopl(level: CInt): CInt

public expect fun ioperm(from: CUlong, num: CUlong, turnOn: CInt): CInt

public expect fun aioRead(aiocbp: MutPtr): CInt

public expect fun aioWrite(aiocbp: MutPtr): CInt

public expect fun aioFsync(op: CInt, aiocbp: MutPtr): CInt

public expect fun aioError(aiocbp: ConstPtr): CInt

public expect fun aioReturn(aiocbp: MutPtr): SsizeT

public expect fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt

public expect fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt

public expect fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt

public expect fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT

public expect fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT

public expect fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt

public expect fun getloadavg(loadavg: MutPtr, nelem: CInt): CInt

public expect fun processVmReadv(pid: PidT, localIov: ConstPtr, liovcnt: CUlong, remoteIov: ConstPtr, riovcnt: CUlong, flags: CUlong): Isize

public expect fun processVmWritev(pid: PidT, localIov: ConstPtr, liovcnt: CUlong, remoteIov: ConstPtr, riovcnt: CUlong, flags: CUlong): Isize

public expect fun futimes(fd: CInt, times: ConstPtr): CInt

public expect fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt

public expect fun abs(i: CInt): CInt

public expect fun labs(i: CLong): CLong

public expect fun rand(): CInt

public expect fun srand(seed: CUint)

public expect fun drand48(): CDouble

public expect fun erand48(xseed: MutPtr): CDouble

public expect fun lrand48(): CLong

public expect fun nrand48(xseed: MutPtr): CLong

public expect fun jrand48(xseed: MutPtr): CLong

public expect fun srand48(seed: CLong)

public expect fun setpwent()

public expect fun endpwent()

public expect fun getpwent(): MutPtr

public expect fun setgrent()

public expect fun endgrent()

public expect fun getgrent(): MutPtr

public expect fun setspent()

public expect fun endspent()

public expect fun getspent(): MutPtr

public expect fun getspnam(name: ConstPtr): MutPtr

// System V IPC
public expect fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt

public expect fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr

public expect fun shmdt(shmaddr: ConstPtr): CInt

public expect fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt

public expect fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt

public expect fun errnoLocation(): MutPtr

// Not available now on Android
public expect fun mremap(addr: MutPtr, len: SizeT, newLen: SizeT, flags: CInt, vararg variadicArgs: Long): MutPtr

public expect fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt

public expect fun globfree(pglob: MutPtr)

public expect fun seekdir(dirp: MutPtr, loc: CLong)

public expect fun telldir(dirp: MutPtr): CLong

public expect fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt

public expect fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt

public expect fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT

public expect fun nlLanginfo(item: NlItem): MutPtr

public expect fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr

public expect fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: MutPtr): CInt

public expect fun schedGetPriorityMax(policy: CInt): CInt

public expect fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt

public expect fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt

public expect fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt

public expect fun mount(src: ConstPtr, target: ConstPtr, fstype: ConstPtr, flags: CUlong, data: ConstPtr): CInt

public expect fun prctl(option: CInt, vararg variadicArgs: Long): CInt

public expect fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt

public expect fun sethostname(name: ConstPtr, len: SizeT): CInt

public expect fun schedGetPriorityMin(policy: CInt): CInt

public expect fun sysinfo(info: MutPtr): CInt

public expect fun sigsuspend(mask: ConstPtr): CInt

public expect fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt

public expect fun semClose(sem: MutPtr): CInt

public expect fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt

public expect fun initgroups(user: ConstPtr, group: GidT): CInt

public expect fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr

public expect fun getgrnam(name: ConstPtr): MutPtr

public expect fun semUnlink(name: ConstPtr): CInt

public expect fun daemon(nochdir: CInt, noclose: CInt): CInt

public expect fun sigwait(set: ConstPtr, sig: MutPtr): CInt

public expect fun getgrgid(gid: GidT): MutPtr

public expect fun popen(command: ConstPtr, mode: ConstPtr): MutPtr

public expect fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt

public expect fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt

public expect fun setmntent(filename: ConstPtr, ty: ConstPtr): MutPtr

public expect fun getmntent(stream: MutPtr): MutPtr

public expect fun addmntent(stream: MutPtr, mnt: ConstPtr): CInt

public expect fun endmntent(streamp: MutPtr): CInt

public expect fun hasmntopt(mnt: ConstPtr, opt: ConstPtr): MutPtr

public expect fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt

public expect fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt

public expect fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT

public expect fun regfree(preg: MutPtr)

public expect fun iconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT

public expect fun iconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT

public expect fun iconvClose(cd: IconvT): CInt

public expect fun gettid(): PidT

public expect fun timerCreate(clockid: ClockidT, sevp: MutPtr, timerid: MutPtr): CInt

public expect fun timerDelete(timerid: TimerT): CInt

public expect fun timerGetoverrun(timerid: TimerT): CInt

public expect fun timerGettime(timerid: TimerT, currValue: MutPtr): CInt

public expect fun timerSettime(timerid: TimerT, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt

public expect fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr

public expect fun schedGetcpu(): CInt

public expect fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt

public expect fun copyFileRange(fdIn: CInt, offIn: MutPtr, fdOut: CInt, offOut: MutPtr, len: SizeT, flags: CUint): SsizeT

public expect fun freopen64(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr

public expect fun fseeko64(stream: MutPtr, offset: Off64T, whence: CInt): CInt

public expect fun fsetpos64(stream: MutPtr, ptr: ConstPtr): CInt

public expect fun ftello64(stream: MutPtr): Off64T
