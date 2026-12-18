// port-lint: source unix/linux_like/linux/musl/b64/powerpc64.rs
package io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.powerpc64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.CcT
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.KeyT
import io.github.kotlinmania.libc.unix.linuxlike.SpeedT
import io.github.kotlinmania.libc.unix.linuxlike.TcflagT
import io.github.kotlinmania.libc.unix.linuxlike.linux.DevT
import io.github.kotlinmania.libc.unix.linuxlike.linux.ModeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.BlkcntT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.InoT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.NCCS
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.OffT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.TimeT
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
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.toUsize

public typealias WcharT = Int

public typealias U64 = CUlong

public typealias S64 = CLong

public typealias NlinkT = ULong

public typealias BlksizeT = CLong

public typealias Stat64 = Stat

public open class Termios(
    public var cIflag: TcflagT,
    public var cOflag: TcflagT,
    public var cCflag: TcflagT,
    public var cLflag: TcflagT,
    public var cCc: MutableList<CcT>,
    public var cLine: CcT,
    public var cIspeed: SpeedT,
    public var cOspeed: SpeedT,
) {
    public open fun clone(): Termios = Termios(cIflag, cOflag, cCflag, cLflag, cCc.toMutableList(), cLine, cIspeed, cOspeed)

    override fun toString(): String = "termios { c_iflag: $cIflag, c_oflag: $cOflag, c_cflag: $cCflag, c_lflag: $cLflag, c_cc: $cCc, c_line: $cLine, __c_ispeed: $cIspeed, __c_ospeed: $cOspeed }"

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
                            FieldSpec("cCc", ((NCCS).toLong() * (PrimitiveLayouts.C_UCHAR).strideBytes), 1L),
                            FieldSpec("cLine", 1L, 1L),
                            FieldSpec("cIspeed", 4L, 4L),
                            FieldSpec("cOspeed", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Termios(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 12L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, NCCS.toIndex())).readNative(addr + 16L).toMutableList(),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cLine")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.cIflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.cOflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.cCflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 12L, value.cLflag)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, NCCS.toIndex())).writeNative(addr + 16L, value.cCc)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cLine"), value.cLine)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed"), value.cIspeed)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed"), value.cOspeed)
                },
            )

        public fun typeLayout(): StructTypeLayout<Termios> = TYPE_LAYOUT
    }
}

public open class Stat(
    public var stDev: DevT,
    public var stIno: InoT,
    public var stNlink: io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.aarch64.NlinkT,
    public var stMode: ModeT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var pad0: CInt,
    public var stRdev: DevT,
    public var stSize: OffT,
    public var stBlksize: io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.aarch64.BlksizeT,
    public var stBlocks: BlkcntT,
    public var stAtime: TimeT,
    public var stAtimeNsec: CLong,
    public var stMtime: TimeT,
    public var stMtimeNsec: CLong,
    public var stCtime: TimeT,
    public var stCtimeNsec: CLong,
    public var unused: MutableList<CLong>,
) {
    public open fun clone(): Stat = Stat(stDev, stIno, stNlink, stMode, stUid, stGid, pad0, stRdev, stSize, stBlksize, stBlocks, stAtime, stAtimeNsec, stMtime, stMtimeNsec, stCtime, stCtimeNsec, unused.toMutableList())

    override fun toString(): String = "stat { st_dev: $stDev, st_ino: $stIno, st_nlink: $stNlink, st_mode: $stMode, st_uid: $stUid, st_gid: $stGid, __pad0: $pad0, st_rdev: $stRdev, st_size: $stSize, st_blksize: $stBlksize, st_blocks: $stBlocks, st_atime: $stAtime, st_atime_nsec: $stAtimeNsec, st_mtime: $stMtime, st_mtime_nsec: $stMtimeNsec, st_ctime: $stCtime, st_ctime_nsec: $stCtimeNsec, __unused: $unused }"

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
                            FieldSpec("pad0", 4L, 4L),
                            FieldSpec("stRdev", 8L, 8L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stBlksize", 4L, 4L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stAtime", 8L, 8L),
                            FieldSpec("stAtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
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
                        (PrimitiveLayouts.C_INT).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec")),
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
                    (PrimitiveLayouts.C_INT).writeNative(addr + 32L, value.pad0)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.stRdev)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.stSize)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 56L, value.stBlksize)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.stBlocks)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.stAtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec"), value.stAtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime"), value.stMtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec"), value.stMtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime"), value.stCtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec"), value.stCtimeNsec)
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 3)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused"), value.unused)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
    }
}

public open class ShmidDs(
    public var shmPerm: io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.aarch64.IpcPerm,
    public var shmAtime: TimeT,
    public var shmDtime: TimeT,
    public var shmCtime: TimeT,
    public var shmSegsz: SizeT,
    public var shmCpid: PidT,
    public var shmLpid: PidT,
    public var shmNattch: CUlong,
    public var unused: MutableList<CUlong>,
) {
    public open fun clone(): ShmidDs = ShmidDs(shmPerm.clone(), shmAtime, shmDtime, shmCtime, shmSegsz, shmCpid, shmLpid, shmNattch, unused.toMutableList())

    override fun toString(): String = "shmid_ds { shm_perm: $shmPerm, shm_atime: $shmAtime, shm_dtime: $shmDtime, shm_ctime: $shmCtime, shm_segsz: $shmSegsz, shm_cpid: $shmCpid, shm_lpid: $shmLpid, shm_nattch: $shmNattch, __unused: $unused }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmidDs",
                    fields =
                        listOf(
                            FieldSpec(
                                "shmPerm",
                                io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.aarch64.IpcPerm
                                    .typeLayout()
                                    .sizeBytes,
                                io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.aarch64.IpcPerm
                                    .typeLayout()
                                    .alignBytes,
                            ),
                            FieldSpec("shmAtime", 8L, 8L),
                            FieldSpec("shmDtime", 8L, 8L),
                            FieldSpec("shmCtime", 8L, 8L),
                            FieldSpec("shmSegsz", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("shmCpid", 4L, 4L),
                            FieldSpec("shmLpid", 4L, 4L),
                            FieldSpec("shmNattch", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("unused", ((2).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ShmidDs(
                        (
                            io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.aarch64.IpcPerm
                                .typeLayout()
                        ).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 2)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused")).toMutableList(),
                    )
                },
                { addr, value ->
                    (
                        io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.aarch64.IpcPerm
                            .typeLayout()
                    ).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm"), value.shmPerm)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime"), value.shmAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime"), value.shmDtime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime"), value.shmCtime)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz"), value.shmSegsz)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid"), value.shmCpid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid"), value.shmLpid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch"), value.shmNattch)
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 2)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused"), value.unused)
                },
            )

        public fun typeLayout(): StructTypeLayout<ShmidDs> = TYPE_LAYOUT
    }
}

public open class IpcPerm(
    public var key: KeyT,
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
    public open fun clone(): IpcPerm = IpcPerm(key, ipcPermKey, uid, gid, cuid, cgid, mode, seq, unused1, unused2)

    override fun toString(): String = "ipc_perm { __key: $key, __ipc_perm_key: $ipcPermKey, uid: $uid, gid: $gid, cuid: $cuid, cgid: $cgid, mode: $mode, __seq: $seq, __unused1: $unused1, __unused2: $unused2 }"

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
                            FieldSpec("unused1", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("unused2", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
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
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2")),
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
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1"), value.unused1)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2"), value.unused2)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpcPerm> = TYPE_LAYOUT
    }
}

public val MADV_SOFT_OFFLINE: CInt = 101.toCInt()

public val MAP_32BIT: CInt = 0x0040.toCInt()

public val O_APPEND: CInt = 1024.toCInt()

public val O_DIRECT: CInt = 0x20000.toCInt()

public val O_DIRECTORY: CInt = 0x4000.toCInt()

public val O_LARGEFILE: CInt = 0x10000.toCInt()

public val O_NOFOLLOW: CInt = 0x8000.toCInt()

public val O_CREAT: CInt = 64.toCInt()

public val O_EXCL: CInt = 128.toCInt()

public val O_NOCTTY: CInt = 256.toCInt()

public val O_NONBLOCK: CInt = 2048.toCInt()

public val O_SYNC: CInt = 1052672.toCInt()

public val O_RSYNC: CInt = 1052672.toCInt()

public val O_DSYNC: CInt = 4096.toCInt()

public val O_ASYNC: CInt = 0x2000.toCInt()

public val ENAMETOOLONG: CInt = 36.toCInt()

public val ENOLCK: CInt = 37.toCInt()

public val ENOSYS: CInt = 38.toCInt()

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

public val EBADMSG: CInt = 74.toCInt()

public val EOVERFLOW: CInt = 75.toCInt()

public val ENOTUNIQ: CInt = 76.toCInt()

public val EBADFD: CInt = 77.toCInt()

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

public val EADDRINUSE: CInt = 98.toCInt()

public val EADDRNOTAVAIL: CInt = 99.toCInt()

public val ENETDOWN: CInt = 100.toCInt()

public val ENETUNREACH: CInt = 101.toCInt()

public val ENETRESET: CInt = 102.toCInt()

public val ECONNABORTED: CInt = 103.toCInt()

public val ECONNRESET: CInt = 104.toCInt()

public val ENOBUFS: CInt = 105.toCInt()

public val EISCONN: CInt = 106.toCInt()

public val ENOTCONN: CInt = 107.toCInt()

public val ESHUTDOWN: CInt = 108.toCInt()

public val ETOOMANYREFS: CInt = 109.toCInt()

public val ETIMEDOUT: CInt = 110.toCInt()

public val ECONNREFUSED: CInt = 111.toCInt()

public val EHOSTDOWN: CInt = 112.toCInt()

public val EHOSTUNREACH: CInt = 113.toCInt()

public val EALREADY: CInt = 114.toCInt()

public val EINPROGRESS: CInt = 115.toCInt()

public val ESTALE: CInt = 116.toCInt()

public val EUCLEAN: CInt = 117.toCInt()

public val ENOTNAM: CInt = 118.toCInt()

public val ENAVAIL: CInt = 119.toCInt()

public val EISNAM: CInt = 120.toCInt()

public val EREMOTEIO: CInt = 121.toCInt()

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

public val ERFKILL: CInt = 132.toCInt()

public val EHWPOISON: CInt = 133.toCInt()

public val MAP_ANON: CInt = 0x0020.toCInt()

public val MAP_GROWSDOWN: CInt = 0x0100.toCInt()

public val MAP_DENYWRITE: CInt = 0x0800.toCInt()

public val MAP_EXECUTABLE: CInt = 0x01000.toCInt()

public val MAP_LOCKED: CInt = 0x80.toCInt()

public val MAP_NORESERVE: CInt = 0x40.toCInt()

public val MAP_POPULATE: CInt = 0x08000.toCInt()

public val MAP_NONBLOCK: CInt = 0x010000.toCInt()

public val MAP_STACK: CInt = 0x020000.toCInt()

public val MAP_HUGETLB: CInt = 0x040000.toCInt()

public val MAP_SYNC: CInt = 0x080000.toCInt()

public val PTRACE_SYSEMU: CInt = 0x1d.toCInt()

public val PTRACE_SYSEMU_SINGLESTEP: CInt = 0x1e.toCInt()

public val SA_ONSTACK: CInt = 0x08000000.toCInt()

public val SA_SIGINFO: CInt = 0x00000004.toCInt()

public val SA_NOCLDWAIT: CInt = 0x00000002.toCInt()

public val SIGCHLD: CInt = 17.toCInt()

public val SIGBUS: CInt = 7.toCInt()

public val SIGTTIN: CInt = 21.toCInt()

public val SIGTTOU: CInt = 22.toCInt()

public val SIGXCPU: CInt = 24.toCInt()

public val SIGXFSZ: CInt = 25.toCInt()

public val SIGVTALRM: CInt = 26.toCInt()

public val SIGPROF: CInt = 27.toCInt()

public val SIGWINCH: CInt = 28.toCInt()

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

public val SIG_SETMASK: CInt = 2.toCInt()

public val SIG_BLOCK: CInt = 0x000000.toCInt()

public val SIG_UNBLOCK: CInt = 0x01.toCInt()

public val F_GETLK: CInt = 5.toCInt()

public val F_GETOWN: CInt = 9.toCInt()

public val F_SETLK: CInt = 6.toCInt()

public val F_SETLKW: CInt = 7.toCInt()

public val F_SETOWN: CInt = 8.toCInt()

public val VEOF: Usize = 4u.toUsize()

public val POLLWRNORM: CShort = 0x100.toCShort()

public val POLLWRBAND: CShort = 0x200.toCShort()

public val SIGSTKSZ: SizeT = 10240u.toUsize()

public val MINSIGSTKSZ: SizeT = 4096u.toUsize()

// Syscall table
public val SYS_RESTART_SYSCALL: CLong = 0.toCLong()

public val SYS_EXIT: CLong = 1.toCLong()

public val SYS_FORK: CLong = 2.toCLong()

public val SYS_READ: CLong = 3.toCLong()

public val SYS_WRITE: CLong = 4.toCLong()

public val SYS_OPEN: CLong = 5.toCLong()

public val SYS_CLOSE: CLong = 6.toCLong()

public val SYS_WAITPID: CLong = 7.toCLong()

public val SYS_CREAT: CLong = 8.toCLong()

public val SYS_LINK: CLong = 9.toCLong()

public val SYS_UNLINK: CLong = 10.toCLong()

public val SYS_EXECVE: CLong = 11.toCLong()

public val SYS_CHDIR: CLong = 12.toCLong()

public val SYS_TIME: CLong = 13.toCLong()

public val SYS_MKNOD: CLong = 14.toCLong()

public val SYS_CHMOD: CLong = 15.toCLong()

public val SYS_LCHOWN: CLong = 16.toCLong()

public val SYS_BREAK: CLong = 17.toCLong()

public val SYS_OLDSTAT: CLong = 18.toCLong()

public val SYS_LSEEK: CLong = 19.toCLong()

public val SYS_GETPID: CLong = 20.toCLong()

public val SYS_MOUNT: CLong = 21.toCLong()

public val SYS_UMOUNT: CLong = 22.toCLong()

public val SYS_SETUID: CLong = 23.toCLong()

public val SYS_GETUID: CLong = 24.toCLong()

public val SYS_STIME: CLong = 25.toCLong()

public val SYS_PTRACE: CLong = 26.toCLong()

public val SYS_ALARM: CLong = 27.toCLong()

public val SYS_OLDFSTAT: CLong = 28.toCLong()

public val SYS_PAUSE: CLong = 29.toCLong()

public val SYS_UTIME: CLong = 30.toCLong()

public val SYS_STTY: CLong = 31.toCLong()

public val SYS_GTTY: CLong = 32.toCLong()

public val SYS_ACCESS: CLong = 33.toCLong()

public val SYS_NICE: CLong = 34.toCLong()

public val SYS_FTIME: CLong = 35.toCLong()

public val SYS_SYNC: CLong = 36.toCLong()

public val SYS_KILL: CLong = 37.toCLong()

public val SYS_RENAME: CLong = 38.toCLong()

public val SYS_MKDIR: CLong = 39.toCLong()

public val SYS_RMDIR: CLong = 40.toCLong()

public val SYS_DUP: CLong = 41.toCLong()

public val SYS_PIPE: CLong = 42.toCLong()

public val SYS_TIMES: CLong = 43.toCLong()

public val SYS_PROF: CLong = 44.toCLong()

public val SYS_BRK: CLong = 45.toCLong()

public val SYS_SETGID: CLong = 46.toCLong()

public val SYS_GETGID: CLong = 47.toCLong()

public val SYS_SIGNAL: CLong = 48.toCLong()

public val SYS_GETEUID: CLong = 49.toCLong()

public val SYS_GETEGID: CLong = 50.toCLong()

public val SYS_ACCT: CLong = 51.toCLong()

public val SYS_UMOUNT2: CLong = 52.toCLong()

public val SYS_LOCK: CLong = 53.toCLong()

public val SYS_IOCTL: CLong = 54.toCLong()

public val SYS_FCNTL: CLong = 55.toCLong()

public val SYS_MPX: CLong = 56.toCLong()

public val SYS_SETPGID: CLong = 57.toCLong()

public val SYS_ULIMIT: CLong = 58.toCLong()

public val SYS_OLDOLDUNAME: CLong = 59.toCLong()

public val SYS_UMASK: CLong = 60.toCLong()

public val SYS_CHROOT: CLong = 61.toCLong()

public val SYS_USTAT: CLong = 62.toCLong()

public val SYS_DUP2: CLong = 63.toCLong()

public val SYS_GETPPID: CLong = 64.toCLong()

public val SYS_GETPGRP: CLong = 65.toCLong()

public val SYS_SETSID: CLong = 66.toCLong()

public val SYS_SIGACTION: CLong = 67.toCLong()

public val SYS_SGETMASK: CLong = 68.toCLong()

public val SYS_SSETMASK: CLong = 69.toCLong()

public val SYS_SETREUID: CLong = 70.toCLong()

public val SYS_SETREGID: CLong = 71.toCLong()

public val SYS_SIGSUSPEND: CLong = 72.toCLong()

public val SYS_SIGPENDING: CLong = 73.toCLong()

public val SYS_SETHOSTNAME: CLong = 74.toCLong()

public val SYS_SETRLIMIT: CLong = 75.toCLong()

public val SYS_GETRLIMIT: CLong = 76.toCLong()

public val SYS_GETRUSAGE: CLong = 77.toCLong()

public val SYS_GETTIMEOFDAY: CLong = 78.toCLong()

public val SYS_SETTIMEOFDAY: CLong = 79.toCLong()

public val SYS_GETGROUPS: CLong = 80.toCLong()

public val SYS_SETGROUPS: CLong = 81.toCLong()

public val SYS_SELECT: CLong = 82.toCLong()

public val SYS_SYMLINK: CLong = 83.toCLong()

public val SYS_OLDLSTAT: CLong = 84.toCLong()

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

public val SYS_FCHOWN: CLong = 95.toCLong()

public val SYS_GETPRIORITY: CLong = 96.toCLong()

public val SYS_SETPRIORITY: CLong = 97.toCLong()

public val SYS_PROFIL: CLong = 98.toCLong()

public val SYS_STATFS: CLong = 99.toCLong()

public val SYS_FSTATFS: CLong = 100.toCLong()

public val SYS_IOPERM: CLong = 101.toCLong()

public val SYS_SOCKETCALL: CLong = 102.toCLong()

public val SYS_SYSLOG: CLong = 103.toCLong()

public val SYS_SETITIMER: CLong = 104.toCLong()

public val SYS_GETITIMER: CLong = 105.toCLong()

public val SYS_STAT: CLong = 106.toCLong()

public val SYS_LSTAT: CLong = 107.toCLong()

public val SYS_FSTAT: CLong = 108.toCLong()

public val SYS_OLDUNAME: CLong = 109.toCLong()

public val SYS_IOPL: CLong = 110.toCLong()

public val SYS_VHANGUP: CLong = 111.toCLong()

public val SYS_IDLE: CLong = 112.toCLong()

public val SYS_VM86: CLong = 113.toCLong()

public val SYS_WAIT4: CLong = 114.toCLong()

public val SYS_SWAPOFF: CLong = 115.toCLong()

public val SYS_SYSINFO: CLong = 116.toCLong()

public val SYS_IPC: CLong = 117.toCLong()

public val SYS_FSYNC: CLong = 118.toCLong()

public val SYS_SIGRETURN: CLong = 119.toCLong()

public val SYS_CLONE: CLong = 120.toCLong()

public val SYS_SETDOMAINNAME: CLong = 121.toCLong()

public val SYS_UNAME: CLong = 122.toCLong()

public val SYS_MODIFY_LDT: CLong = 123.toCLong()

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
public val SYS_SETFSUID: CLong = 138.toCLong()

public val SYS_SETFSGID: CLong = 139.toCLong()

public val SYS_LLSEEK: CLong = 140.toCLong()

public val SYS_GETDENTS: CLong = 141.toCLong()

public val SYS_NEWSELECT: CLong = 142.toCLong()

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

public val SYS_SETRESUID: CLong = 164.toCLong()

public val SYS_GETRESUID: CLong = 165.toCLong()

public val SYS_QUERY_MODULE: CLong = 166.toCLong()

public val SYS_POLL: CLong = 167.toCLong()

public val SYS_NFSSERVCTL: CLong = 168.toCLong()

public val SYS_SETRESGID: CLong = 169.toCLong()

public val SYS_GETRESGID: CLong = 170.toCLong()

public val SYS_PRCTL: CLong = 171.toCLong()

public val SYS_RT_SIGRETURN: CLong = 172.toCLong()

public val SYS_RT_SIGACTION: CLong = 173.toCLong()

public val SYS_RT_SIGPROCMASK: CLong = 174.toCLong()

public val SYS_RT_SIGPENDING: CLong = 175.toCLong()

public val SYS_RT_SIGTIMEDWAIT: CLong = 176.toCLong()

public val SYS_RT_SIGQUEUEINFO: CLong = 177.toCLong()

public val SYS_RT_SIGSUSPEND: CLong = 178.toCLong()

public val SYS_PREAD64: CLong = 179.toCLong()

public val SYS_PWRITE64: CLong = 180.toCLong()

public val SYS_CHOWN: CLong = 181.toCLong()

public val SYS_GETCWD: CLong = 182.toCLong()

public val SYS_CAPGET: CLong = 183.toCLong()

public val SYS_CAPSET: CLong = 184.toCLong()

public val SYS_SIGALTSTACK: CLong = 185.toCLong()

public val SYS_SENDFILE: CLong = 186.toCLong()

public val SYS_GETPMSG: CLong = 187.toCLong()

// some people actually want streams
public val SYS_PUTPMSG: CLong = 188.toCLong()

// some people actually want streams
public val SYS_VFORK: CLong = 189.toCLong()

public val SYS_UGETRLIMIT: CLong = 190.toCLong()

// SuS compliant getrlimit
public val SYS_READAHEAD: CLong = 191.toCLong()

public val SYS_PCICONFIG_READ: CLong = 198.toCLong()

public val SYS_PCICONFIG_WRITE: CLong = 199.toCLong()

public val SYS_PCICONFIG_IOBASE: CLong = 200.toCLong()

public val SYS_MULTIPLEXER: CLong = 201.toCLong()

public val SYS_GETDENTS64: CLong = 202.toCLong()

public val SYS_PIVOT_ROOT: CLong = 203.toCLong()

public val SYS_MADVISE: CLong = 205.toCLong()

public val SYS_MINCORE: CLong = 206.toCLong()

public val SYS_GETTID: CLong = 207.toCLong()

public val SYS_TKILL: CLong = 208.toCLong()

public val SYS_SETXATTR: CLong = 209.toCLong()

public val SYS_LSETXATTR: CLong = 210.toCLong()

public val SYS_FSETXATTR: CLong = 211.toCLong()

public val SYS_GETXATTR: CLong = 212.toCLong()

public val SYS_LGETXATTR: CLong = 213.toCLong()

public val SYS_FGETXATTR: CLong = 214.toCLong()

public val SYS_LISTXATTR: CLong = 215.toCLong()

public val SYS_LLISTXATTR: CLong = 216.toCLong()

public val SYS_FLISTXATTR: CLong = 217.toCLong()

public val SYS_REMOVEXATTR: CLong = 218.toCLong()

public val SYS_LREMOVEXATTR: CLong = 219.toCLong()

public val SYS_FREMOVEXATTR: CLong = 220.toCLong()

public val SYS_FUTEX: CLong = 221.toCLong()

public val SYS_SCHED_SETAFFINITY: CLong = 222.toCLong()

public val SYS_SCHED_GETAFFINITY: CLong = 223.toCLong()

public val SYS_TUXCALL: CLong = 225.toCLong()

public val SYS_IO_SETUP: CLong = 227.toCLong()

public val SYS_IO_DESTROY: CLong = 228.toCLong()

public val SYS_IO_GETEVENTS: CLong = 229.toCLong()

public val SYS_IO_SUBMIT: CLong = 230.toCLong()

public val SYS_IO_CANCEL: CLong = 231.toCLong()

public val SYS_SET_TID_ADDRESS: CLong = 232.toCLong()

public val SYS_EXIT_GROUP: CLong = 234.toCLong()

public val SYS_LOOKUP_DCOOKIE: CLong = 235.toCLong()

public val SYS_EPOLL_CREATE: CLong = 236.toCLong()

public val SYS_EPOLL_CTL: CLong = 237.toCLong()

public val SYS_EPOLL_WAIT: CLong = 238.toCLong()

public val SYS_REMAP_FILE_PAGES: CLong = 239.toCLong()

public val SYS_TIMER_CREATE: CLong = 240.toCLong()

public val SYS_TIMER_SETTIME: CLong = 241.toCLong()

public val SYS_TIMER_GETTIME: CLong = 242.toCLong()

public val SYS_TIMER_GETOVERRUN: CLong = 243.toCLong()

public val SYS_TIMER_DELETE: CLong = 244.toCLong()

public val SYS_CLOCK_SETTIME: CLong = 245.toCLong()

public val SYS_CLOCK_GETTIME: CLong = 246.toCLong()

public val SYS_CLOCK_GETRES: CLong = 247.toCLong()

public val SYS_CLOCK_NANOSLEEP: CLong = 248.toCLong()

public val SYS_SWAPCONTEXT: CLong = 249.toCLong()

public val SYS_TGKILL: CLong = 250.toCLong()

public val SYS_UTIMES: CLong = 251.toCLong()

public val SYS_STATFS64: CLong = 252.toCLong()

public val SYS_FSTATFS64: CLong = 253.toCLong()

public val SYS_RTAS: CLong = 255.toCLong()

public val SYS_SYS_DEBUG_SETCONTEXT: CLong = 256.toCLong()

public val SYS_MIGRATE_PAGES: CLong = 258.toCLong()

public val SYS_MBIND: CLong = 259.toCLong()

public val SYS_GET_MEMPOLICY: CLong = 260.toCLong()

public val SYS_SET_MEMPOLICY: CLong = 261.toCLong()

public val SYS_MQ_OPEN: CLong = 262.toCLong()

public val SYS_MQ_UNLINK: CLong = 263.toCLong()

public val SYS_MQ_TIMEDSEND: CLong = 264.toCLong()

public val SYS_MQ_TIMEDRECEIVE: CLong = 265.toCLong()

public val SYS_MQ_NOTIFY: CLong = 266.toCLong()

public val SYS_MQ_GETSETATTR: CLong = 267.toCLong()

public val SYS_KEXEC_LOAD: CLong = 268.toCLong()

public val SYS_ADD_KEY: CLong = 269.toCLong()

public val SYS_REQUEST_KEY: CLong = 270.toCLong()

public val SYS_KEYCTL: CLong = 271.toCLong()

public val SYS_WAITID: CLong = 272.toCLong()

public val SYS_IOPRIO_SET: CLong = 273.toCLong()

public val SYS_IOPRIO_GET: CLong = 274.toCLong()

public val SYS_INOTIFY_INIT: CLong = 275.toCLong()

public val SYS_INOTIFY_ADD_WATCH: CLong = 276.toCLong()

public val SYS_INOTIFY_RM_WATCH: CLong = 277.toCLong()

public val SYS_SPU_RUN: CLong = 278.toCLong()

public val SYS_SPU_CREATE: CLong = 279.toCLong()

public val SYS_PSELECT6: CLong = 280.toCLong()

public val SYS_PPOLL: CLong = 281.toCLong()

public val SYS_UNSHARE: CLong = 282.toCLong()

public val SYS_SPLICE: CLong = 283.toCLong()

public val SYS_TEE: CLong = 284.toCLong()

public val SYS_VMSPLICE: CLong = 285.toCLong()

public val SYS_OPENAT: CLong = 286.toCLong()

public val SYS_MKDIRAT: CLong = 287.toCLong()

public val SYS_MKNODAT: CLong = 288.toCLong()

public val SYS_FCHOWNAT: CLong = 289.toCLong()

public val SYS_FUTIMESAT: CLong = 290.toCLong()

public val SYS_NEWFSTATAT: CLong = 291.toCLong()

public val SYS_UNLINKAT: CLong = 292.toCLong()

public val SYS_RENAMEAT: CLong = 293.toCLong()

public val SYS_LINKAT: CLong = 294.toCLong()

public val SYS_SYMLINKAT: CLong = 295.toCLong()

public val SYS_READLINKAT: CLong = 296.toCLong()

public val SYS_FCHMODAT: CLong = 297.toCLong()

public val SYS_FACCESSAT: CLong = 298.toCLong()

public val SYS_GET_ROBUST_LIST: CLong = 299.toCLong()

public val SYS_SET_ROBUST_LIST: CLong = 300.toCLong()

public val SYS_MOVE_PAGES: CLong = 301.toCLong()

public val SYS_GETCPU: CLong = 302.toCLong()

public val SYS_EPOLL_PWAIT: CLong = 303.toCLong()

public val SYS_UTIMENSAT: CLong = 304.toCLong()

public val SYS_SIGNALFD: CLong = 305.toCLong()

public val SYS_TIMERFD_CREATE: CLong = 306.toCLong()

public val SYS_EVENTFD: CLong = 307.toCLong()

public val SYS_SYNC_FILE_RANGE2: CLong = 308.toCLong()

public val SYS_FALLOCATE: CLong = 309.toCLong()

public val SYS_SUBPAGE_PROT: CLong = 310.toCLong()

public val SYS_TIMERFD_SETTIME: CLong = 311.toCLong()

public val SYS_TIMERFD_GETTIME: CLong = 312.toCLong()

public val SYS_SIGNALFD4: CLong = 313.toCLong()

public val SYS_EVENTFD2: CLong = 314.toCLong()

public val SYS_EPOLL_CREATE1: CLong = 315.toCLong()

public val SYS_DUP3: CLong = 316.toCLong()

public val SYS_PIPE2: CLong = 317.toCLong()

public val SYS_INOTIFY_INIT1: CLong = 318.toCLong()

public val SYS_PERF_EVENT_OPEN: CLong = 319.toCLong()

public val SYS_PREADV: CLong = 320.toCLong()

public val SYS_PWRITEV: CLong = 321.toCLong()

public val SYS_RT_TGSIGQUEUEINFO: CLong = 322.toCLong()

public val SYS_FANOTIFY_INIT: CLong = 323.toCLong()

public val SYS_FANOTIFY_MARK: CLong = 324.toCLong()

public val SYS_PRLIMIT64: CLong = 325.toCLong()

public val SYS_SOCKET: CLong = 326.toCLong()

public val SYS_BIND: CLong = 327.toCLong()

public val SYS_CONNECT: CLong = 328.toCLong()

public val SYS_LISTEN: CLong = 329.toCLong()

public val SYS_ACCEPT: CLong = 330.toCLong()

public val SYS_GETSOCKNAME: CLong = 331.toCLong()

public val SYS_GETPEERNAME: CLong = 332.toCLong()

public val SYS_SOCKETPAIR: CLong = 333.toCLong()

public val SYS_SEND: CLong = 334.toCLong()

public val SYS_SENDTO: CLong = 335.toCLong()

public val SYS_RECV: CLong = 336.toCLong()

public val SYS_RECVFROM: CLong = 337.toCLong()

public val SYS_SHUTDOWN: CLong = 338.toCLong()

public val SYS_SETSOCKOPT: CLong = 339.toCLong()

public val SYS_GETSOCKOPT: CLong = 340.toCLong()

public val SYS_SENDMSG: CLong = 341.toCLong()

public val SYS_RECVMSG: CLong = 342.toCLong()

public val SYS_RECVMMSG: CLong = 343.toCLong()

public val SYS_ACCEPT4: CLong = 344.toCLong()

public val SYS_NAME_TO_HANDLE_AT: CLong = 345.toCLong()

public val SYS_OPEN_BY_HANDLE_AT: CLong = 346.toCLong()

public val SYS_CLOCK_ADJTIME: CLong = 347.toCLong()

public val SYS_SYNCFS: CLong = 348.toCLong()

public val SYS_SENDMMSG: CLong = 349.toCLong()

public val SYS_SETNS: CLong = 350.toCLong()

public val SYS_PROCESS_VM_READV: CLong = 351.toCLong()

public val SYS_PROCESS_VM_WRITEV: CLong = 352.toCLong()

public val SYS_FINIT_MODULE: CLong = 353.toCLong()

public val SYS_KCMP: CLong = 354.toCLong()

public val SYS_SCHED_SETATTR: CLong = 355.toCLong()

public val SYS_SCHED_GETATTR: CLong = 356.toCLong()

public val SYS_RENAMEAT2: CLong = 357.toCLong()

public val SYS_SECCOMP: CLong = 358.toCLong()

public val SYS_GETRANDOM: CLong = 359.toCLong()

public val SYS_MEMFD_CREATE: CLong = 360.toCLong()

public val SYS_BPF: CLong = 361.toCLong()

public val SYS_EXECVEAT: CLong = 362.toCLong()

public val SYS_SWITCH_ENDIAN: CLong = 363.toCLong()

public val SYS_USERFAULTFD: CLong = 364.toCLong()

public val SYS_MEMBARRIER: CLong = 365.toCLong()

public val SYS_MLOCK2: CLong = 378.toCLong()

public val SYS_COPY_FILE_RANGE: CLong = 379.toCLong()

public val SYS_PREADV2: CLong = 380.toCLong()

public val SYS_PWRITEV2: CLong = 381.toCLong()

public val SYS_KEXEC_FILE_LOAD: CLong = 382.toCLong()

public val SYS_STATX: CLong = 383.toCLong()

public val SYS_PKEY_ALLOC: CLong = 384.toCLong()

public val SYS_PKEY_FREE: CLong = 385.toCLong()

public val SYS_PKEY_MPROTECT: CLong = 386.toCLong()

public val SYS_RSEQ: CLong = 387.toCLong()

public val SYS_IO_PGETEVENTS: CLong = 388.toCLong()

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

public val SYS_QUOTACTL_FD: CLong = 443.toCLong()

public val SYS_LANDLOCK_CREATE_RULESET: CLong = 444.toCLong()

public val SYS_LANDLOCK_ADD_RULE: CLong = 445.toCLong()

public val SYS_LANDLOCK_RESTRICT_SELF: CLong = 446.toCLong()

public val SYS_MEMFD_SECRET: CLong = 447.toCLong()

public val SYS_PROCESS_MRELEASE: CLong = 448.toCLong()

public val SYS_FUTEX_WAITV: CLong = 449.toCLong()

public val SYS_SET_MEMPOLICY_HOME_NODE: CLong = 450.toCLong()

public val EDEADLK: CInt = 35.toCInt()

public val EDEADLOCK: CInt = 58.toCInt()

public val EXTPROC: TcflagT = 0x10000000u.toCUint()

public val VEOL: Usize = 6u.toUsize()

public val VEOL2: Usize = 8u.toUsize()

public val VMIN: Usize = 5u.toUsize()

public val IEXTEN: TcflagT = 0x00000400u.toCUint()

public val TOSTOP: TcflagT = 0x00400000u.toCUint()

public val FLUSHO: TcflagT = 0x00800000u.toCUint()

public val MCL_CURRENT: CInt = 0x2000.toCInt()

public val MCL_FUTURE: CInt = 0x4000.toCInt()

public val MCL_ONFAULT: CInt = 0x8000.toCInt()

public val CBAUD: TcflagT = 0xffu.toCUint()

public val TAB1: CInt = 0x400.toCInt()

public val TAB2: CInt = 0x800.toCInt()

public val TAB3: CInt = 0xc00.toCInt()

public val CR1: CInt = 0x1000.toCInt()

public val CR2: CInt = 0x2000.toCInt()

public val CR3: CInt = 0x3000.toCInt()

public val FF1: CInt = 0x4000.toCInt()

public val BS1: CInt = 0x8000.toCInt()

public val VT1: CInt = 0x10000.toCInt()

public val VWERASE: Usize = 10u.toUsize()

public val VREPRINT: Usize = 11u.toUsize()

public val VSUSP: Usize = 12u.toUsize()

public val VSTART: Usize = 13u.toUsize()

public val VSTOP: Usize = 14u.toUsize()

public val VDISCARD: Usize = 16u.toUsize()

public val VTIME: Usize = 7u.toUsize()

public val IXON: TcflagT = 0x00000200u.toCUint()

public val IXOFF: TcflagT = 0x00000400u.toCUint()

public val ONLCR: TcflagT = 0x2u.toCUint()

public val CSIZE: TcflagT = 0x00000300u.toCUint()

public val CS6: TcflagT = 0x00000100u.toCUint()

public val CS7: TcflagT = 0x00000200u.toCUint()

public val CS8: TcflagT = 0x00000300u.toCUint()

public val CSTOPB: TcflagT = 0x00000400u.toCUint()

public val CREAD: TcflagT = 0x00000800u.toCUint()

public val PARENB: TcflagT = 0x00001000u.toCUint()

public val PARODD: TcflagT = 0x00002000u.toCUint()

public val HUPCL: TcflagT = 0x00004000u.toCUint()

public val CLOCAL: TcflagT = 0x00008000u.toCUint()

public val ECHOKE: TcflagT = 0x00000001u.toCUint()

public val ECHOE: TcflagT = 0x00000002u.toCUint()

public val ECHOK: TcflagT = 0x00000004u.toCUint()

public val ECHONL: TcflagT = 0x00000010u.toCUint()

public val ECHOPRT: TcflagT = 0x00000020u.toCUint()

public val ECHOCTL: TcflagT = 0x00000040u.toCUint()

public val ISIG: TcflagT = 0x00000080u.toCUint()

public val ICANON: TcflagT = 0x00000100u.toCUint()

public val PENDIN: TcflagT = 0x20000000u.toCUint()

public val NOFLSH: TcflagT = 0x80000000u.toCUint()

public val CIBAUD: TcflagT = 16711680u.toCUint()

public val CBAUDEX: TcflagT = 16u.toCUint()

public val VSWTC: Usize = 9u.toUsize()

public val OLCUC: TcflagT = 4u.toCUint()

public val NLDLY: TcflagT = 768u.toCUint()

public val CRDLY: TcflagT = 12288u.toCUint()

public val TABDLY: TcflagT = 3072u.toCUint()

public val BSDLY: TcflagT = 32768u.toCUint()

public val FFDLY: TcflagT = 16384u.toCUint()

public val VTDLY: TcflagT = 65536u.toCUint()

public val XTABS: TcflagT = 3072u.toCUint()

public val B57600: SpeedT = 16u.toCUint()

public val B115200: SpeedT = 17u.toCUint()

public val B230400: SpeedT = 18u.toCUint()

public val B460800: SpeedT = 19u.toCUint()

public val B500000: SpeedT = 20u.toCUint()

public val B576000: SpeedT = 21u.toCUint()

public val B921600: SpeedT = 22u.toCUint()

public val B1000000: SpeedT = 23u.toCUint()

public val B1152000: SpeedT = 24u.toCUint()

public val B1500000: SpeedT = 25u.toCUint()

public val B2000000: SpeedT = 26u.toCUint()

public val B2500000: SpeedT = 27u.toCUint()

public val B3000000: SpeedT = 28u.toCUint()

public val B3500000: SpeedT = 29u.toCUint()

public val B4000000: SpeedT = 30u.toCUint()
