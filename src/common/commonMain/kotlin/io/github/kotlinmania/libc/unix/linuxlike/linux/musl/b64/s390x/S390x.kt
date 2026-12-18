// port-lint: source unix/linux_like/linux/musl/b64/s390x.rs
package io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.s390x

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CFloat
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.FsidT
import io.github.kotlinmania.libc.unix.linuxlike.KeyT
import io.github.kotlinmania.libc.unix.linuxlike.SpeedT
import io.github.kotlinmania.libc.unix.linuxlike.TcflagT
import io.github.kotlinmania.libc.unix.linuxlike.linux.DevT
import io.github.kotlinmania.libc.unix.linuxlike.linux.ModeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.BlkcntT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.FsblkcntT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.FsfilcntT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.InoT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.OffT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.TimeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.SigsetT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.StackT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

public typealias BlksizeT = Long

public typealias NlinkT = ULong

public typealias WcharT = Int

public typealias GregT = ULong

public typealias U64 = ULong

public typealias S64 = Long

public typealias Statfs64 = Statfs

public typealias Stat64 = Stat

public open class IpcPerm(
    public var key: KeyT,
    public var ipcPermKey: KeyT,
    public var uid: UidT,
    public var gid: GidT,
    public var cuid: UidT,
    public var cgid: GidT,
    public var mode: ModeT,
    public var seq: CInt,
    public var pad1: CLong,
    public var pad2: CLong,
) {
    public open fun clone(): IpcPerm = IpcPerm(key, ipcPermKey, uid, gid, cuid, cgid, mode, seq, pad1, pad2)

    override fun toString(): String = "ipc_perm { __key: $key, __ipc_perm_key: $ipcPermKey, uid: $uid, gid: $gid, cuid: $cuid, cgid: $cgid, mode: $mode, __seq: $seq, __pad1: $pad1, __pad2: $pad2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IpcPerm> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IpcPerm",
                    fields =
                        listOf(
                            FieldSpec("key", 4L, 4L),
                            FieldSpec("ipcPermKey", 4L, 4L),
                            FieldSpec("uid", 4L, 4L),
                            FieldSpec("gid", 4L, 4L),
                            FieldSpec("cuid", 4L, 4L),
                            FieldSpec("cgid", 4L, 4L),
                            FieldSpec("mode", 4L, 4L),
                            FieldSpec("seq", 4L, 4L),
                            FieldSpec("pad1", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("pad2", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IpcPerm(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 28L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad1")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad2")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.key)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.ipcPermKey)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.uid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.gid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.cuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.cgid)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.mode)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 28L, value.seq)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad1"), value.pad1)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad2"), value.pad2)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpcPerm> = TYPE_LAYOUT
    }
}

public open class Stat(
    public var stDev: DevT,
    public var stIno: InoT,
    public var stNlink: io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.aarch64.NlinkT,
    public var stMode: ModeT,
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
    public var stBlksize: io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.aarch64.BlksizeT,
    public var stBlocks: BlkcntT,
    public var unused: MutableList<CLong>,
) {
    public open fun clone(): Stat = Stat(stDev, stIno, stNlink, stMode, stUid, stGid, stRdev, stSize, stAtime, stAtimeNsec, stMtime, stMtimeNsec, stCtime, stCtimeNsec, stBlksize, stBlocks, unused.toMutableList())

    override fun toString(): String = "stat { st_dev: $stDev, st_ino: $stIno, st_nlink: $stNlink, st_mode: $stMode, st_uid: $stUid, st_gid: $stGid, st_rdev: $stRdev, st_size: $stSize, st_atime: $stAtime, st_atime_nsec: $stAtimeNsec, st_mtime: $stMtime, st_mtime_nsec: $stMtimeNsec, st_ctime: $stCtime, st_ctime_nsec: $stCtimeNsec, st_blksize: $stBlksize, st_blocks: $stBlocks, __unused: $unused }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stDev", 8L, 8L),
                            FieldSpec("stIno", 8L, 8L),
                            FieldSpec("stNlink", 4L, 4L),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", 8L, 8L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stAtime", 8L, 8L),
                            FieldSpec("stAtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stBlksize", 4L, 4L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("unused", ((3).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 3)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.stIno)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.stMode)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.stGid)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.stRdev)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.stSize)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.stAtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec"), value.stAtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime"), value.stMtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec"), value.stMtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime"), value.stCtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec"), value.stCtimeNsec)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize"), value.stBlksize)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks"), value.stBlocks)
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 3)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused"), value.unused)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
    }
}

public open class Statfs(
    public var fType: CUint,
    public var fBsize: CUint,
    public var fBlocks: FsblkcntT,
    public var fBfree: FsblkcntT,
    public var fBavail: FsblkcntT,
    public var fFiles: FsfilcntT,
    public var fFfree: FsfilcntT,
    public var fFsid: FsidT,
    public var fNamelen: CUint,
    public var fFrsize: CUint,
    public var fFlags: CUint,
    public var fSpare: MutableList<CUint>,
) {
    public open fun clone(): Statfs = Statfs(fType, fBsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid.clone(), fNamelen, fFrsize, fFlags, fSpare.toMutableList())

    override fun toString(): String = "statfs { f_type: $fType, f_bsize: $fBsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_fsid: $fFsid, f_namelen: $fNamelen, f_frsize: $fFrsize, f_flags: $fFlags, f_spare: $fSpare }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs",
                    fields =
                        listOf(
                            FieldSpec("fType", 4L, 4L),
                            FieldSpec("fBsize", 4L, 4L),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFsid", FsidT.typeLayout().sizeBytes, FsidT.typeLayout().alignBytes),
                            FieldSpec("fNamelen", 4L, 4L),
                            FieldSpec("fFrsize", 4L, 4L),
                            FieldSpec("fFlags", 4L, 4L),
                            FieldSpec("fSpare", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 8L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 16L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 24L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 32L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 40L),
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.fType)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.fBsize)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 8L, value.fBlocks)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 16L, value.fBfree)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 24L, value.fBavail)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 32L, value.fFiles)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 40L, value.fFfree)
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen"), value.fNamelen)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags"), value.fFlags)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statfs> = TYPE_LAYOUT
    }
}

public open class PswT(
    public var mask: CUlong,
    public var addr: CUlong,
) {
    public open fun clone(): PswT = PswT(mask, addr)

    override fun toString(): String = "__psw_t { mask: $mask, addr: $addr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PswT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PswT",
                    fields =
                        listOf(
                            FieldSpec("mask", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("addr", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PswT(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mask")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("addr")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mask"), value.mask)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("addr"), value.addr)
                },
            )

        public fun typeLayout(): StructTypeLayout<PswT> = TYPE_LAYOUT
    }
}

public open class FpregsetT(
    public var fpc: CUint,
    public var fprs: List<FpregT>,
) {
    public open fun clone(): FpregsetT = FpregsetT(fpc, fprs)

    override fun toString(): String = "fpregset_t { fpc: $fpc, fprs: $fprs }"

    public companion object
}

public open class McontextT(
    public var psw: PswT,
    public var gregs: MutableList<CUlong>,
    public var aregs: MutableList<CUint>,
    public var fpregs: FpregsetT,
) {
    public open fun clone(): McontextT = McontextT(psw, gregs.toMutableList(), aregs.toMutableList(), fpregs)

    override fun toString(): String = "mcontext_t { psw: $psw, gregs: $gregs, aregs: $aregs, fpregs: $fpregs }"

    public companion object
}

public open class UcontextT internal constructor(
    public var ucFlags: CUlong,
    ucLinkCtorArg: MutPtr,
    public var ucStack: StackT,
    ucMcontextCtorArg: McontextT,
    public var ucSigmask: SigsetT,
) {
    public var ucLink: MutPtr = ucLinkCtorArg
        internal set

    public var ucMcontext: McontextT = ucMcontextCtorArg
        internal set

    public open fun clone(): UcontextT = UcontextT(ucFlags, ucLink, ucStack.clone(), ucMcontext.clone(), ucSigmask.clone())

    override fun toString(): String = "ucontext_t { uc_flags: $ucFlags, uc_link: $ucLink, uc_stack: $ucStack, uc_mcontext: $ucMcontext, uc_sigmask: $ucSigmask }"

    public companion object {
        public operator fun invoke(
            ucFlags: CUlong,
            ucLink: MutPtr,
            ucStack: StackT,
            ucMcontext: McontextT,
            ucSigmask: SigsetT,
        ): UcontextT =
            UcontextT(
                ucFlags = ucFlags,
                ucLinkCtorArg = ucLink,
                ucStack = ucStack,
                ucMcontextCtorArg = ucMcontext,
                ucSigmask = ucSigmask,
            )
    }
}

public open class FpregT(
    public var d: CDouble? = null,
    public var f: CFloat? = null,
) {
    public open fun eq(other: FpregT): Boolean = kotlin.error("traits")

    public override fun hashCode(): Int {
        kotlin.error("traits")
    }

    override fun equals(other: Any?): Boolean =
        when (other) {
            is FpregT -> this.eq(other)
            else -> false
        }

    public companion object {
        public fun typeLayout(): TypeLayout<FpregT> =
            object : TypeLayout<FpregT> {
                override val alignBytes: Long = listOf((PrimitiveLayouts.C_DOUBLE).alignBytes, (PrimitiveLayouts.C_FLOAT).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveLayouts.C_DOUBLE).sizeBytes, (PrimitiveLayouts.C_FLOAT).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): FpregT =
                    FpregT(d = (PrimitiveLayouts.C_DOUBLE).readNative(addr), f = (PrimitiveLayouts.C_FLOAT).readNative(addr))
                override fun writeNative(addr: Long, value: FpregT) {
                    value.d?.let { (PrimitiveLayouts.C_DOUBLE).writeNative(addr, it) }
                    value.f?.let { (PrimitiveLayouts.C_FLOAT).writeNative(addr, it) }
                }
            }
    }
}

public val VEOF: Usize = 4u.toUsize()

public val EUCLEAN: CInt = 117.toCInt()

public val ENOTNAM: CInt = 118.toCInt()

public val ENAVAIL: CInt = 119.toCInt()

public val EISNAM: CInt = 120.toCInt()

public val EREMOTEIO: CInt = 121.toCInt()

public val EADDRINUSE: CInt = 98.toCInt()

public val EADDRNOTAVAIL: CInt = 99.toCInt()

public val ECONNABORTED: CInt = 103.toCInt()

public val ECONNREFUSED: CInt = 111.toCInt()

public val ECONNRESET: CInt = 104.toCInt()

public val EDEADLK: CInt = 35.toCInt()

public val ENOSYS: CInt = 38.toCInt()

public val ENOTCONN: CInt = 107.toCInt()

public val ETIMEDOUT: CInt = 110.toCInt()

public val O_APPEND: CInt = 1024.toCInt()

public val O_CREAT: CInt = 64.toCInt()

public val O_EXCL: CInt = 128.toCInt()

public val O_LARGEFILE: CInt = 0x8000.toCInt()

public val O_NONBLOCK: CInt = 2048.toCInt()

public val SA_NOCLDWAIT: CInt = 2.toCInt()

public val SA_ONSTACK: CInt = 0x08000000.toCInt()

public val SA_SIGINFO: CInt = 4.toCInt()

public val SIGBUS: CInt = 7.toCInt()

public val SIGSTKSZ: SizeT = 10240u.toUsize()

public val MINSIGSTKSZ: SizeT = 4096u.toUsize()

public val SIG_SETMASK: CInt = 2.toCInt()

public val O_NOCTTY: CInt = 256.toCInt()

public val O_SYNC: CInt = 1052672.toCInt()

public val O_RSYNC: CInt = 1052672.toCInt()

public val O_DSYNC: CInt = 4096.toCInt()

public val O_DIRECT: CInt = 0x4000.toCInt()

public val O_DIRECTORY: CInt = 0x10000.toCInt()

public val O_NOFOLLOW: CInt = 0x20000.toCInt()

public val MADV_SOFT_OFFLINE: CInt = 101.toCInt()

public val MAP_GROWSDOWN: CInt = 0x0100.toCInt()

public val MAP_LOCKED: CInt = 0x02000.toCInt()

public val MAP_NORESERVE: CInt = 0x04000.toCInt()

public val MAP_ANON: CInt = 0x0020.toCInt()

public val MAP_DENYWRITE: CInt = 0x0800.toCInt()

public val MAP_EXECUTABLE: CInt = 0x01000.toCInt()

public val MAP_POPULATE: CInt = 0x08000.toCInt()

public val MAP_NONBLOCK: CInt = 0x010000.toCInt()

public val MAP_STACK: CInt = 0x020000.toCInt()

public val MAP_HUGETLB: CInt = 0x040000.toCInt()

public val MAP_SYNC: CInt = 0x080000.toCInt()

public val PTRACE_SYSEMU: CInt = 31.toCInt()

public val PTRACE_SYSEMU_SINGLESTEP: CInt = 32.toCInt()

public val EDEADLOCK: CInt = 35.toCInt()

public val ENAMETOOLONG: CInt = 36.toCInt()

public val ENOLCK: CInt = 37.toCInt()

public val ENOTEMPTY: CInt = 39.toCInt()

public val ELOOP: CInt = 40.toCInt()

public val ENOMSG: CInt = 42.toCInt()

public val EIDRM: CInt = 43.toCInt()

public val ECHRNG: CInt = 44.toCInt()

public val EL2NSYNC: CInt = 45.toCInt()

public val EL3HLT: CInt = 46.toCInt()

public val EL3RST: CInt = 47.toCInt()

public val ELNRNG: CInt = 48.toCInt()

public val EUNATCH: CInt = 49.toCInt()

public val ENOCSI: CInt = 50.toCInt()

public val EL2HLT: CInt = 51.toCInt()

public val EBADE: CInt = 52.toCInt()

public val EBADR: CInt = 53.toCInt()

public val EXFULL: CInt = 54.toCInt()

public val ENOANO: CInt = 55.toCInt()

public val EBADRQC: CInt = 56.toCInt()

public val EBADSLT: CInt = 57.toCInt()

public val EMULTIHOP: CInt = 72.toCInt()

public val EOVERFLOW: CInt = 75.toCInt()

public val ENOTUNIQ: CInt = 76.toCInt()

public val EBADFD: CInt = 77.toCInt()

public val EBADMSG: CInt = 74.toCInt()

public val EREMCHG: CInt = 78.toCInt()

public val ELIBACC: CInt = 79.toCInt()

public val ELIBBAD: CInt = 80.toCInt()

public val ELIBSCN: CInt = 81.toCInt()

public val ELIBMAX: CInt = 82.toCInt()

public val ELIBEXEC: CInt = 83.toCInt()

public val EILSEQ: CInt = 84.toCInt()

public val ERESTART: CInt = 85.toCInt()

public val ESTRPIPE: CInt = 86.toCInt()

public val EUSERS: CInt = 87.toCInt()

public val ENOTSOCK: CInt = 88.toCInt()

public val EDESTADDRREQ: CInt = 89.toCInt()

public val EMSGSIZE: CInt = 90.toCInt()

public val EPROTOTYPE: CInt = 91.toCInt()

public val ENOPROTOOPT: CInt = 92.toCInt()

public val EPROTONOSUPPORT: CInt = 93.toCInt()

public val ESOCKTNOSUPPORT: CInt = 94.toCInt()

public val EOPNOTSUPP: CInt = 95.toCInt()

public val ENOTSUP: CInt = EOPNOTSUPP

public val EPFNOSUPPORT: CInt = 96.toCInt()

public val EAFNOSUPPORT: CInt = 97.toCInt()

public val ENETDOWN: CInt = 100.toCInt()

public val ENETUNREACH: CInt = 101.toCInt()

public val ENETRESET: CInt = 102.toCInt()

public val ENOBUFS: CInt = 105.toCInt()

public val EISCONN: CInt = 106.toCInt()

public val ESHUTDOWN: CInt = 108.toCInt()

public val ETOOMANYREFS: CInt = 109.toCInt()

public val EHOSTDOWN: CInt = 112.toCInt()

public val EHOSTUNREACH: CInt = 113.toCInt()

public val EALREADY: CInt = 114.toCInt()

public val EINPROGRESS: CInt = 115.toCInt()

public val ESTALE: CInt = 116.toCInt()

public val EDQUOT: CInt = 122.toCInt()

public val ENOMEDIUM: CInt = 123.toCInt()

public val EMEDIUMTYPE: CInt = 124.toCInt()

public val ECANCELED: CInt = 125.toCInt()

public val ENOKEY: CInt = 126.toCInt()

public val EKEYEXPIRED: CInt = 127.toCInt()

public val EKEYREVOKED: CInt = 128.toCInt()

public val EKEYREJECTED: CInt = 129.toCInt()

public val EOWNERDEAD: CInt = 130.toCInt()

public val ENOTRECOVERABLE: CInt = 131.toCInt()

public val EHWPOISON: CInt = 133.toCInt()

public val ERFKILL: CInt = 132.toCInt()

public val SIGTTIN: CInt = 21.toCInt()

public val SIGTTOU: CInt = 22.toCInt()

public val SIGXCPU: CInt = 24.toCInt()

public val SIGXFSZ: CInt = 25.toCInt()

public val SIGVTALRM: CInt = 26.toCInt()

public val SIGPROF: CInt = 27.toCInt()

public val SIGWINCH: CInt = 28.toCInt()

public val SIGCHLD: CInt = 17.toCInt()

public val SIGUSR1: CInt = 10.toCInt()

public val SIGUSR2: CInt = 12.toCInt()

public val SIGCONT: CInt = 18.toCInt()

public val SIGSTOP: CInt = 19.toCInt()

public val SIGTSTP: CInt = 20.toCInt()

public val SIGURG: CInt = 23.toCInt()

public val SIGIO: CInt = 29.toCInt()

public val SIGSYS: CInt = 31.toCInt()

public val SIGSTKFLT: CInt = 16.toCInt()

public val SIGPOLL: CInt = 29.toCInt()

public val SIGPWR: CInt = 30.toCInt()

public val SIG_BLOCK: CInt = 0x000000.toCInt()

public val SIG_UNBLOCK: CInt = 0x01.toCInt()

public val O_ASYNC: CInt = 0x2000.toCInt()

public val VEOL: Usize = 11u.toUsize()

public val VEOL2: Usize = 16u.toUsize()

public val VMIN: Usize = 6u.toUsize()

public val IEXTEN: TcflagT = 0x00008000u.toCUint()

public val TOSTOP: TcflagT = 0x00000100u.toCUint()

public val FLUSHO: TcflagT = 0x00001000u.toCUint()

public val EXTPROC: TcflagT = 0x00010000u.toCUint()

public val MCL_CURRENT: CInt = 0x0001.toCInt()

public val MCL_FUTURE: CInt = 0x0002.toCInt()

public val MCL_ONFAULT: CInt = 0x0004.toCInt()

public val F_GETLK: CInt = 5.toCInt()

public val F_GETOWN: CInt = 9.toCInt()

public val F_SETOWN: CInt = 8.toCInt()

public val F_SETLK: CInt = 6.toCInt()

public val F_SETLKW: CInt = 7.toCInt()

public val VTIME: Usize = 5u.toUsize()

public val VSWTC: Usize = 7u.toUsize()

public val VSTART: Usize = 8u.toUsize()

public val VSTOP: Usize = 9u.toUsize()

public val VSUSP: Usize = 10u.toUsize()

public val VREPRINT: Usize = 12u.toUsize()

public val VDISCARD: Usize = 13u.toUsize()

public val VWERASE: Usize = 14u.toUsize()

public val OLCUC: TcflagT = 2u.toCUint()

public val ONLCR: TcflagT = 4u.toCUint()

public val NLDLY: TcflagT = 256u.toCUint()

public val CRDLY: TcflagT = 1536u.toCUint()

public val CR1: TcflagT = 0x00000200u.toCUint()

public val CR2: TcflagT = 0x00000400u.toCUint()

public val CR3: TcflagT = 0x00000600u.toCUint()

public val TABDLY: TcflagT = 6144u.toCUint()

public val TAB1: TcflagT = 0x00000800u.toCUint()

public val TAB2: TcflagT = 0x00001000u.toCUint()

public val TAB3: TcflagT = 0x00001800u.toCUint()

public val BSDLY: TcflagT = 8192u.toCUint()

public val BS1: TcflagT = 0x00002000u.toCUint()

public val FFDLY: TcflagT = 32768u.toCUint()

public val FF1: TcflagT = 0x00008000u.toCUint()

public val VTDLY: TcflagT = 16384u.toCUint()

public val VT1: TcflagT = 0x00004000u.toCUint()

public val XTABS: TcflagT = 6144u.toCUint()

public val CBAUD: SpeedT = 4111u.toCUint()

public val CSIZE: TcflagT = 48u.toCUint()

public val CS6: TcflagT = 16u.toCUint()

public val CS7: TcflagT = 32u.toCUint()

public val CS8: TcflagT = 48u.toCUint()

public val CSTOPB: TcflagT = 64u.toCUint()

public val CREAD: TcflagT = 128u.toCUint()

public val PARENB: TcflagT = 256u.toCUint()

public val PARODD: TcflagT = 512u.toCUint()

public val HUPCL: TcflagT = 1024u.toCUint()

public val CLOCAL: TcflagT = 2048u.toCUint()

public val CBAUDEX: TcflagT = 4096u.toCUint()

public val B57600: SpeedT = 4097u.toCUint()

public val B115200: SpeedT = 4098u.toCUint()

public val B230400: SpeedT = 4099u.toCUint()

public val B460800: SpeedT = 4100u.toCUint()

public val B500000: SpeedT = 4101u.toCUint()

public val B576000: SpeedT = 4102u.toCUint()

public val B921600: SpeedT = 4103u.toCUint()

public val B1000000: SpeedT = 4104u.toCUint()

public val B1152000: SpeedT = 4105u.toCUint()

public val B1500000: SpeedT = 4106u.toCUint()

public val B2000000: SpeedT = 4107u.toCUint()

public val B2500000: SpeedT = 4108u.toCUint()

public val B3000000: SpeedT = 4109u.toCUint()

public val B3500000: SpeedT = 4110u.toCUint()

public val B4000000: SpeedT = 4111u.toCUint()

public val CIBAUD: TcflagT = 269418496u.toCUint()

public val ISIG: TcflagT = 1u.toCUint()

public val ICANON: TcflagT = 2u.toCUint()

public val ECHOE: TcflagT = 16u.toCUint()

public val ECHOK: TcflagT = 32u.toCUint()

public val ECHONL: TcflagT = 64u.toCUint()

public val NOFLSH: TcflagT = 128u.toCUint()

public val ECHOCTL: TcflagT = 512u.toCUint()

public val ECHOPRT: TcflagT = 1024u.toCUint()

public val ECHOKE: TcflagT = 2048u.toCUint()

public val PENDIN: TcflagT = 16384u.toCUint()

public val POLLWRNORM: CShort = 0x100.toCShort()

public val POLLWRBAND: CShort = 0x200.toCShort()

public val IXON: TcflagT = 1024u.toCUint()

public val IXOFF: TcflagT = 4096u.toCUint()

public val SYS_EXIT: CLong = 1.toCLong()

public val SYS_FORK: CLong = 2.toCLong()

public val SYS_READ: CLong = 3.toCLong()

public val SYS_WRITE: CLong = 4.toCLong()

public val SYS_OPEN: CLong = 5.toCLong()

public val SYS_CLOSE: CLong = 6.toCLong()

public val SYS_RESTART_SYSCALL: CLong = 7.toCLong()

public val SYS_CREAT: CLong = 8.toCLong()

public val SYS_LINK: CLong = 9.toCLong()

public val SYS_UNLINK: CLong = 10.toCLong()

public val SYS_EXECVE: CLong = 11.toCLong()

public val SYS_CHDIR: CLong = 12.toCLong()

public val SYS_MKNOD: CLong = 14.toCLong()

public val SYS_CHMOD: CLong = 15.toCLong()

public val SYS_LSEEK: CLong = 19.toCLong()

public val SYS_GETPID: CLong = 20.toCLong()

public val SYS_MOUNT: CLong = 21.toCLong()

public val SYS_UMOUNT: CLong = 22.toCLong()

public val SYS_PTRACE: CLong = 26.toCLong()

public val SYS_ALARM: CLong = 27.toCLong()

public val SYS_PAUSE: CLong = 29.toCLong()

public val SYS_UTIME: CLong = 30.toCLong()

public val SYS_ACCESS: CLong = 33.toCLong()

public val SYS_NICE: CLong = 34.toCLong()

public val SYS_SYNC: CLong = 36.toCLong()

public val SYS_KILL: CLong = 37.toCLong()

public val SYS_RENAME: CLong = 38.toCLong()

public val SYS_MKDIR: CLong = 39.toCLong()

public val SYS_RMDIR: CLong = 40.toCLong()

public val SYS_DUP: CLong = 41.toCLong()

public val SYS_PIPE: CLong = 42.toCLong()

public val SYS_TIMES: CLong = 43.toCLong()

public val SYS_BRK: CLong = 45.toCLong()

public val SYS_SIGNAL: CLong = 48.toCLong()

public val SYS_ACCT: CLong = 51.toCLong()

public val SYS_UMOUNT2: CLong = 52.toCLong()

public val SYS_IOCTL: CLong = 54.toCLong()

public val SYS_FCNTL: CLong = 55.toCLong()

public val SYS_SETPGID: CLong = 57.toCLong()

public val SYS_UMASK: CLong = 60.toCLong()

public val SYS_CHROOT: CLong = 61.toCLong()

public val SYS_USTAT: CLong = 62.toCLong()

public val SYS_DUP2: CLong = 63.toCLong()

public val SYS_GETPPID: CLong = 64.toCLong()

public val SYS_GETPGRP: CLong = 65.toCLong()

public val SYS_SETSID: CLong = 66.toCLong()

public val SYS_SIGACTION: CLong = 67.toCLong()

public val SYS_SIGSUSPEND: CLong = 72.toCLong()

public val SYS_SIGPENDING: CLong = 73.toCLong()

public val SYS_SETHOSTNAME: CLong = 74.toCLong()

public val SYS_SETRLIMIT: CLong = 75.toCLong()

public val SYS_GETRUSAGE: CLong = 77.toCLong()

public val SYS_GETTIMEOFDAY: CLong = 78.toCLong()

public val SYS_SETTIMEOFDAY: CLong = 79.toCLong()

public val SYS_SYMLINK: CLong = 83.toCLong()

public val SYS_READLINK: CLong = 85.toCLong()

public val SYS_USELIB: CLong = 86.toCLong()

public val SYS_SWAPON: CLong = 87.toCLong()

public val SYS_REBOOT: CLong = 88.toCLong()

public val SYS_READDIR: CLong = 89.toCLong()

public val SYS_MMAP: CLong = 90.toCLong()

public val SYS_MUNMAP: CLong = 91.toCLong()

public val SYS_TRUNCATE: CLong = 92.toCLong()

public val SYS_FTRUNCATE: CLong = 93.toCLong()

public val SYS_FCHMOD: CLong = 94.toCLong()

public val SYS_GETPRIORITY: CLong = 96.toCLong()

public val SYS_SETPRIORITY: CLong = 97.toCLong()

public val SYS_STATFS: CLong = 99.toCLong()

public val SYS_FSTATFS: CLong = 100.toCLong()

public val SYS_SOCKETCALL: CLong = 102.toCLong()

public val SYS_SYSLOG: CLong = 103.toCLong()

public val SYS_SETITIMER: CLong = 104.toCLong()

public val SYS_GETITIMER: CLong = 105.toCLong()

public val SYS_STAT: CLong = 106.toCLong()

public val SYS_LSTAT: CLong = 107.toCLong()

public val SYS_FSTAT: CLong = 108.toCLong()

public val SYS_LOOKUP_DCOOKIE: CLong = 110.toCLong()

public val SYS_VHANGUP: CLong = 111.toCLong()

public val SYS_IDLE: CLong = 112.toCLong()

public val SYS_WAIT4: CLong = 114.toCLong()

public val SYS_SWAPOFF: CLong = 115.toCLong()

public val SYS_SYSINFO: CLong = 116.toCLong()

public val SYS_IPC: CLong = 117.toCLong()

public val SYS_FSYNC: CLong = 118.toCLong()

public val SYS_SIGRETURN: CLong = 119.toCLong()

public val SYS_CLONE: CLong = 120.toCLong()

public val SYS_SETDOMAINNAME: CLong = 121.toCLong()

public val SYS_UNAME: CLong = 122.toCLong()

public val SYS_ADJTIMEX: CLong = 124.toCLong()

public val SYS_MPROTECT: CLong = 125.toCLong()

public val SYS_SIGPROCMASK: CLong = 126.toCLong()

public val SYS_CREATE_MODULE: CLong = 127.toCLong()

public val SYS_INIT_MODULE: CLong = 128.toCLong()

public val SYS_DELETE_MODULE: CLong = 129.toCLong()

public val SYS_GET_KERNEL_SYMS: CLong = 130.toCLong()

public val SYS_QUOTACTL: CLong = 131.toCLong()

public val SYS_GETPGID: CLong = 132.toCLong()

public val SYS_FCHDIR: CLong = 133.toCLong()

public val SYS_BDFLUSH: CLong = 134.toCLong()

public val SYS_SYSFS: CLong = 135.toCLong()

public val SYS_PERSONALITY: CLong = 136.toCLong()

public val SYS_AFS_SYSCALL: CLong = 137.toCLong()

// Syscall for Andrew File System
public val SYS_GETDENTS: CLong = 141.toCLong()

public val SYS_SELECT: CLong = 142.toCLong()

public val SYS_FLOCK: CLong = 143.toCLong()

public val SYS_MSYNC: CLong = 144.toCLong()

public val SYS_READV: CLong = 145.toCLong()

public val SYS_WRITEV: CLong = 146.toCLong()

public val SYS_GETSID: CLong = 147.toCLong()

public val SYS_FDATASYNC: CLong = 148.toCLong()

public val SYS_SYSCTL: CLong = 149.toCLong()

public val SYS_MLOCK: CLong = 150.toCLong()

public val SYS_MUNLOCK: CLong = 151.toCLong()

public val SYS_MLOCKALL: CLong = 152.toCLong()

public val SYS_MUNLOCKALL: CLong = 153.toCLong()

public val SYS_SCHED_SETPARAM: CLong = 154.toCLong()

public val SYS_SCHED_GETPARAM: CLong = 155.toCLong()

public val SYS_SCHED_SETSCHEDULER: CLong = 156.toCLong()

public val SYS_SCHED_GETSCHEDULER: CLong = 157.toCLong()

public val SYS_SCHED_YIELD: CLong = 158.toCLong()

public val SYS_SCHED_GET_PRIORITY_MAX: CLong = 159.toCLong()

public val SYS_SCHED_GET_PRIORITY_MIN: CLong = 160.toCLong()

public val SYS_SCHED_RR_GET_INTERVAL: CLong = 161.toCLong()

public val SYS_NANOSLEEP: CLong = 162.toCLong()

public val SYS_MREMAP: CLong = 163.toCLong()

public val SYS_QUERY_MODULE: CLong = 167.toCLong()

public val SYS_POLL: CLong = 168.toCLong()

public val SYS_NFSSERVCTL: CLong = 169.toCLong()

public val SYS_PRCTL: CLong = 172.toCLong()

public val SYS_RT_SIGRETURN: CLong = 173.toCLong()

public val SYS_RT_SIGACTION: CLong = 174.toCLong()

public val SYS_RT_SIGPROCMASK: CLong = 175.toCLong()

public val SYS_RT_SIGPENDING: CLong = 176.toCLong()

public val SYS_RT_SIGTIMEDWAIT: CLong = 177.toCLong()

public val SYS_RT_SIGQUEUEINFO: CLong = 178.toCLong()

public val SYS_RT_SIGSUSPEND: CLong = 179.toCLong()

public val SYS_PREAD64: CLong = 180.toCLong()

public val SYS_PWRITE64: CLong = 181.toCLong()

public val SYS_GETCWD: CLong = 183.toCLong()

public val SYS_CAPGET: CLong = 184.toCLong()

public val SYS_CAPSET: CLong = 185.toCLong()

public val SYS_SIGALTSTACK: CLong = 186.toCLong()

public val SYS_SENDFILE: CLong = 187.toCLong()

public val SYS_GETPMSG: CLong = 188.toCLong()

public val SYS_PUTPMSG: CLong = 189.toCLong()

public val SYS_VFORK: CLong = 190.toCLong()

public val SYS_GETRLIMIT: CLong = 191.toCLong()

public val SYS_LCHOWN: CLong = 198.toCLong()

public val SYS_GETUID: CLong = 199.toCLong()

public val SYS_GETGID: CLong = 200.toCLong()

public val SYS_GETEUID: CLong = 201.toCLong()

public val SYS_GETEGID: CLong = 202.toCLong()

public val SYS_SETREUID: CLong = 203.toCLong()

public val SYS_SETREGID: CLong = 204.toCLong()

public val SYS_GETGROUPS: CLong = 205.toCLong()

public val SYS_SETGROUPS: CLong = 206.toCLong()

public val SYS_FCHOWN: CLong = 207.toCLong()

public val SYS_SETRESUID: CLong = 208.toCLong()

public val SYS_GETRESUID: CLong = 209.toCLong()

public val SYS_SETRESGID: CLong = 210.toCLong()

public val SYS_GETRESGID: CLong = 211.toCLong()

public val SYS_CHOWN: CLong = 212.toCLong()

public val SYS_SETUID: CLong = 213.toCLong()

public val SYS_SETGID: CLong = 214.toCLong()

public val SYS_SETFSUID: CLong = 215.toCLong()

public val SYS_SETFSGID: CLong = 216.toCLong()

public val SYS_PIVOT_ROOT: CLong = 217.toCLong()

public val SYS_MINCORE: CLong = 218.toCLong()

public val SYS_MADVISE: CLong = 219.toCLong()

public val SYS_GETDENTS64: CLong = 220.toCLong()

public val SYS_READAHEAD: CLong = 222.toCLong()

public val SYS_SETXATTR: CLong = 224.toCLong()

public val SYS_LSETXATTR: CLong = 225.toCLong()

public val SYS_FSETXATTR: CLong = 226.toCLong()

public val SYS_GETXATTR: CLong = 227.toCLong()

public val SYS_LGETXATTR: CLong = 228.toCLong()

public val SYS_FGETXATTR: CLong = 229.toCLong()

public val SYS_LISTXATTR: CLong = 230.toCLong()

public val SYS_LLISTXATTR: CLong = 231.toCLong()

public val SYS_FLISTXATTR: CLong = 232.toCLong()

public val SYS_REMOVEXATTR: CLong = 233.toCLong()

public val SYS_LREMOVEXATTR: CLong = 234.toCLong()

public val SYS_FREMOVEXATTR: CLong = 235.toCLong()

public val SYS_GETTID: CLong = 236.toCLong()

public val SYS_TKILL: CLong = 237.toCLong()

public val SYS_FUTEX: CLong = 238.toCLong()

public val SYS_SCHED_SETAFFINITY: CLong = 239.toCLong()

public val SYS_SCHED_GETAFFINITY: CLong = 240.toCLong()

public val SYS_TGKILL: CLong = 241.toCLong()

public val SYS_IO_SETUP: CLong = 243.toCLong()

public val SYS_IO_DESTROY: CLong = 244.toCLong()

public val SYS_IO_GETEVENTS: CLong = 245.toCLong()

public val SYS_IO_SUBMIT: CLong = 246.toCLong()

public val SYS_IO_CANCEL: CLong = 247.toCLong()

public val SYS_EXIT_GROUP: CLong = 248.toCLong()

public val SYS_EPOLL_CREATE: CLong = 249.toCLong()

public val SYS_EPOLL_CTL: CLong = 250.toCLong()

public val SYS_EPOLL_WAIT: CLong = 251.toCLong()

public val SYS_SET_TID_ADDRESS: CLong = 252.toCLong()

public val SYS_FADVISE64: CLong = 253.toCLong()

public val SYS_TIMER_CREATE: CLong = 254.toCLong()

public val SYS_TIMER_SETTIME: CLong = 255.toCLong()

public val SYS_TIMER_GETTIME: CLong = 256.toCLong()

public val SYS_TIMER_GETOVERRUN: CLong = 257.toCLong()

public val SYS_TIMER_DELETE: CLong = 258.toCLong()

public val SYS_CLOCK_SETTIME: CLong = 259.toCLong()

public val SYS_CLOCK_GETTIME: CLong = 260.toCLong()

public val SYS_CLOCK_GETRES: CLong = 261.toCLong()

public val SYS_CLOCK_NANOSLEEP: CLong = 262.toCLong()

public val SYS_STATFS64: CLong = 265.toCLong()

public val SYS_FSTATFS64: CLong = 266.toCLong()

public val SYS_REMAP_FILE_PAGES: CLong = 267.toCLong()

public val SYS_MBIND: CLong = 268.toCLong()

public val SYS_GET_MEMPOLICY: CLong = 269.toCLong()

public val SYS_SET_MEMPOLICY: CLong = 270.toCLong()

public val SYS_MQ_OPEN: CLong = 271.toCLong()

public val SYS_MQ_UNLINK: CLong = 272.toCLong()

public val SYS_MQ_TIMEDSEND: CLong = 273.toCLong()

public val SYS_MQ_TIMEDRECEIVE: CLong = 274.toCLong()

public val SYS_MQ_NOTIFY: CLong = 275.toCLong()

public val SYS_MQ_GETSETATTR: CLong = 276.toCLong()

public val SYS_KEXEC_LOAD: CLong = 277.toCLong()

public val SYS_ADD_KEY: CLong = 278.toCLong()

public val SYS_REQUEST_KEY: CLong = 279.toCLong()

public val SYS_KEYCTL: CLong = 280.toCLong()

public val SYS_WAITID: CLong = 281.toCLong()

public val SYS_IOPRIO_SET: CLong = 282.toCLong()

public val SYS_IOPRIO_GET: CLong = 283.toCLong()

public val SYS_INOTIFY_INIT: CLong = 284.toCLong()

public val SYS_INOTIFY_ADD_WATCH: CLong = 285.toCLong()

public val SYS_INOTIFY_RM_WATCH: CLong = 286.toCLong()

public val SYS_MIGRATE_PAGES: CLong = 287.toCLong()

public val SYS_OPENAT: CLong = 288.toCLong()

public val SYS_MKDIRAT: CLong = 289.toCLong()

public val SYS_MKNODAT: CLong = 290.toCLong()

public val SYS_FCHOWNAT: CLong = 291.toCLong()

public val SYS_FUTIMESAT: CLong = 292.toCLong()

public val SYS_NEWFSTATAT: CLong = 293.toCLong()

public val SYS_UNLINKAT: CLong = 294.toCLong()

public val SYS_RENAMEAT: CLong = 295.toCLong()

public val SYS_LINKAT: CLong = 296.toCLong()

public val SYS_SYMLINKAT: CLong = 297.toCLong()

public val SYS_READLINKAT: CLong = 298.toCLong()

public val SYS_FCHMODAT: CLong = 299.toCLong()

public val SYS_FACCESSAT: CLong = 300.toCLong()

public val SYS_PSELECT6: CLong = 301.toCLong()

public val SYS_PPOLL: CLong = 302.toCLong()

public val SYS_UNSHARE: CLong = 303.toCLong()

public val SYS_SET_ROBUST_LIST: CLong = 304.toCLong()

public val SYS_GET_ROBUST_LIST: CLong = 305.toCLong()

public val SYS_SPLICE: CLong = 306.toCLong()

public val SYS_SYNC_FILE_RANGE: CLong = 307.toCLong()

public val SYS_TEE: CLong = 308.toCLong()

public val SYS_VMSPLICE: CLong = 309.toCLong()

public val SYS_MOVE_PAGES: CLong = 310.toCLong()

public val SYS_GETCPU: CLong = 311.toCLong()

public val SYS_EPOLL_PWAIT: CLong = 312.toCLong()

public val SYS_UTIMES: CLong = 313.toCLong()

public val SYS_FALLOCATE: CLong = 314.toCLong()

public val SYS_UTIMENSAT: CLong = 315.toCLong()

public val SYS_SIGNALFD: CLong = 316.toCLong()

public val SYS_TIMERFD: CLong = 317.toCLong()

public val SYS_EVENTFD: CLong = 318.toCLong()

public val SYS_TIMERFD_CREATE: CLong = 319.toCLong()

public val SYS_TIMERFD_SETTIME: CLong = 320.toCLong()

public val SYS_TIMERFD_GETTIME: CLong = 321.toCLong()

public val SYS_SIGNALFD4: CLong = 322.toCLong()

public val SYS_EVENTFD2: CLong = 323.toCLong()

public val SYS_INOTIFY_INIT1: CLong = 324.toCLong()

public val SYS_PIPE2: CLong = 325.toCLong()

public val SYS_DUP3: CLong = 326.toCLong()

public val SYS_EPOLL_CREATE1: CLong = 327.toCLong()

public val SYS_PREADV: CLong = 328.toCLong()

public val SYS_PWRITEV: CLong = 329.toCLong()

public val SYS_RT_TGSIGQUEUEINFO: CLong = 330.toCLong()

public val SYS_PERF_EVENT_OPEN: CLong = 331.toCLong()

public val SYS_FANOTIFY_INIT: CLong = 332.toCLong()

public val SYS_FANOTIFY_MARK: CLong = 333.toCLong()

public val SYS_PRLIMIT64: CLong = 334.toCLong()

public val SYS_NAME_TO_HANDLE_AT: CLong = 335.toCLong()

public val SYS_OPEN_BY_HANDLE_AT: CLong = 336.toCLong()

public val SYS_CLOCK_ADJTIME: CLong = 337.toCLong()

public val SYS_SYNCFS: CLong = 338.toCLong()

public val SYS_SETNS: CLong = 339.toCLong()

public val SYS_PROCESS_VM_READV: CLong = 340.toCLong()

public val SYS_PROCESS_VM_WRITEV: CLong = 341.toCLong()

public val SYS_S390_RUNTIME_INSTR: CLong = 342.toCLong()

public val SYS_KCMP: CLong = 343.toCLong()

public val SYS_FINIT_MODULE: CLong = 344.toCLong()

public val SYS_SCHED_SETATTR: CLong = 345.toCLong()

public val SYS_SCHED_GETATTR: CLong = 346.toCLong()

public val SYS_RENAMEAT2: CLong = 347.toCLong()

public val SYS_SECCOMP: CLong = 348.toCLong()

public val SYS_GETRANDOM: CLong = 349.toCLong()

public val SYS_MEMFD_CREATE: CLong = 350.toCLong()

public val SYS_BPF: CLong = 351.toCLong()

public val SYS_S390_PCI_MMIO_WRITE: CLong = 352.toCLong()

public val SYS_S390_PCI_MMIO_READ: CLong = 353.toCLong()

public val SYS_EXECVEAT: CLong = 354.toCLong()

public val SYS_USERFAULTFD: CLong = 355.toCLong()

public val SYS_MEMBARRIER: CLong = 356.toCLong()

public val SYS_RECVMMSG: CLong = 357.toCLong()

public val SYS_SENDMMSG: CLong = 358.toCLong()

public val SYS_SOCKET: CLong = 359.toCLong()

public val SYS_SOCKETPAIR: CLong = 360.toCLong()

public val SYS_BIND: CLong = 361.toCLong()

public val SYS_CONNECT: CLong = 362.toCLong()

public val SYS_LISTEN: CLong = 363.toCLong()

public val SYS_ACCEPT4: CLong = 364.toCLong()

public val SYS_GETSOCKOPT: CLong = 365.toCLong()

public val SYS_SETSOCKOPT: CLong = 366.toCLong()

public val SYS_GETSOCKNAME: CLong = 367.toCLong()

public val SYS_GETPEERNAME: CLong = 368.toCLong()

public val SYS_SENDTO: CLong = 369.toCLong()

public val SYS_SENDMSG: CLong = 370.toCLong()

public val SYS_RECVFROM: CLong = 371.toCLong()

public val SYS_RECVMSG: CLong = 372.toCLong()

public val SYS_SHUTDOWN: CLong = 373.toCLong()

public val SYS_MLOCK2: CLong = 374.toCLong()

public val SYS_COPY_FILE_RANGE: CLong = 375.toCLong()

public val SYS_PREADV2: CLong = 376.toCLong()

public val SYS_PWRITEV2: CLong = 377.toCLong()

public val SYS_S390_GUARDED_STORAGE: CLong = 378.toCLong()

public val SYS_STATX: CLong = 379.toCLong()

public val SYS_S390_STHYI: CLong = 380.toCLong()

public val SYS_KEXEC_FILE_LOAD: CLong = 381.toCLong()

public val SYS_IO_PGETEVENTS: CLong = 382.toCLong()

public val SYS_RSEQ: CLong = 383.toCLong()

public val SYS_PKEY_MPROTECT: CLong = 384.toCLong()

public val SYS_PKEY_ALLOC: CLong = 385.toCLong()

public val SYS_PKEY_FREE: CLong = 386.toCLong()

public val SYS_SEMTIMEDOP: CLong = 392.toCLong()

public val SYS_SEMGET: CLong = 393.toCLong()

public val SYS_SEMCTL: CLong = 394.toCLong()

public val SYS_SHMGET: CLong = 395.toCLong()

public val SYS_SHMCTL: CLong = 396.toCLong()

public val SYS_SHMAT: CLong = 397.toCLong()

public val SYS_SHMDT: CLong = 398.toCLong()

public val SYS_MSGGET: CLong = 399.toCLong()

public val SYS_MSGSND: CLong = 400.toCLong()

public val SYS_MSGRCV: CLong = 401.toCLong()

public val SYS_MSGCTL: CLong = 402.toCLong()

public val SYS_PIDFD_SEND_SIGNAL: CLong = 424.toCLong()

public val SYS_IO_URING_SETUP: CLong = 425.toCLong()

public val SYS_IO_URING_ENTER: CLong = 426.toCLong()

public val SYS_IO_URING_REGISTER: CLong = 427.toCLong()

public val SYS_OPEN_TREE: CLong = 428.toCLong()

public val SYS_MOVE_MOUNT: CLong = 429.toCLong()

public val SYS_FSOPEN: CLong = 430.toCLong()

public val SYS_FSCONFIG: CLong = 431.toCLong()

public val SYS_FSMOUNT: CLong = 432.toCLong()

public val SYS_FSPICK: CLong = 433.toCLong()

public val SYS_PIDFD_OPEN: CLong = 434.toCLong()

public val SYS_CLONE3: CLong = 435.toCLong()

public val SYS_CLOSE_RANGE: CLong = 436.toCLong()

public val SYS_OPENAT2: CLong = 437.toCLong()

public val SYS_PIDFD_GETFD: CLong = 438.toCLong()

public val SYS_FACCESSAT2: CLong = 439.toCLong()

public val SYS_PROCESS_MADVISE: CLong = 440.toCLong()

public val SYS_EPOLL_PWAIT2: CLong = 441.toCLong()

public val SYS_MOUNT_SETATTR: CLong = 442.toCLong()

public val SYS_LANDLOCK_CREATE_RULESET: CLong = 444.toCLong()

public val SYS_LANDLOCK_ADD_RULE: CLong = 445.toCLong()

public val SYS_LANDLOCK_RESTRICT_SELF: CLong = 446.toCLong()

public val SYS_MEMFD_SECRET: CLong = 447.toCLong()

public val SYS_PROCESS_MRELEASE: CLong = 448.toCLong()

public val SYS_FUTEX_WAITV: CLong = 449.toCLong()

public val SYS_SET_MEMPOLICY_HOME_NODE: CLong = 450.toCLong()

public val SYS_CACHESTAT: CLong = 451.toCLong()

public val SYS_FCHMODAT2: CLong = 452.toCLong()

public val SYS_MSEAL: CLong = 462.toCLong()
