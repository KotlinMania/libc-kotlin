@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd15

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
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.Rusage
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.Timeval
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.UintptrT
import io.github.kotlinmania.libc.unix.bsd.BlkcntT
import io.github.kotlinmania.libc.unix.bsd.FsidT
import io.github.kotlinmania.libc.unix.bsd.OffT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.IpcPerm
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.ModeT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.SigsetT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.VmSizeT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.BlksizeT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.COMMLEN
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.FflagsT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.FixptT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.KI_EMULNAMELEN
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.KI_NGROUPS
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.KI_NSPARE_INT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.KI_NSPARE_LONG
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.KvaddrT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.LOCKNAMELEN
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.LOGINCLASSLEN
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.LOGNAMELEN
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.LwpidT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.MAXCOMLEN
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.Priority
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.SegszT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.TDNAMLEN
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.VmProtT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.WMESGLEN
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.aarch64.TimeT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public open class ShmidDs(
    public var shmPerm: IpcPerm,
    public var shmSegsz: SizeT,
    public var shmLpid: PidT,
    public var shmCpid: PidT,
    public var shmNattch: ShmattT,
    public var shmAtime: TimeT,
    public var shmDtime: TimeT,
    public var shmCtime: TimeT,
) {
    public open fun clone(): ShmidDs = ShmidDs(shmPerm, shmSegsz, shmLpid, shmCpid, shmNattch, shmAtime, shmDtime, shmCtime)

    override fun toString(): String = "shmid_ds { shm_perm: $shmPerm, shm_segsz: $shmSegsz, shm_lpid: $shmLpid, shm_cpid: $shmCpid, shm_nattch: $shmNattch, shm_atime: $shmAtime, shm_dtime: $shmDtime, shm_ctime: $shmCtime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmidDs",
                    fields =
                        listOf(
                            FieldSpec("shmPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("shmSegsz", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("shmLpid", 4L, 4L),
                            FieldSpec("shmCpid", 4L, 4L),
                            FieldSpec("shmNattch", 4L, 4L),
                            FieldSpec("shmAtime", 8L, 8L),
                            FieldSpec("shmDtime", 8L, 8L),
                            FieldSpec("shmCtime", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ShmidDs(
                        (IpcPerm.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm"), value.shmPerm)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz"), value.shmSegsz)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid"), value.shmLpid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid"), value.shmCpid)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch"), value.shmNattch)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime"), value.shmAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime"), value.shmDtime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime"), value.shmCtime)
                },
            )

        public fun typeLayout(): StructTypeLayout<ShmidDs> = TYPE_LAYOUT
    }
}

public open class Kevent internal constructor(
    public var ident: UintptrT,
    public var filter: CShort,
    public var flags: CUshort,
    public var fflags: CUint,
    public var data: Long,
    udataCtorArg: MutPtr,
    public var ext: ULongArray,
) {
    public var udata: MutPtr = udataCtorArg
        internal set

    public open fun clone(): Kevent = Kevent(ident, filter, flags, fflags, data, udata, ext.copyOf())

    override fun toString(): String = "kevent { ident: $ident, filter: $filter, flags: $flags, fflags: $fflags, data: $data, udata: $udata, ext: ${ext.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Kevent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Kevent",
                    fields =
                        listOf(
                            FieldSpec("ident", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("filter", 2L, 2L),
                            FieldSpec("flags", 2L, 2L),
                            FieldSpec("fflags", 4L, 4L),
                            FieldSpec("data", 8L, 8L),
                            FieldSpec("udata", 8L, 8L),
                            FieldSpec("ext", 32L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Kevent(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ident")),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("filter")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("flags")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fflags")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("data")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("udata")),
                        (PrimitiveArrayLayouts.uLongArray(4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ext")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ident"), value.ident)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("filter"), value.filter)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("flags"), value.flags)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fflags"), value.fflags)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("data"), value.data)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("udata"), value.udata)
                    (PrimitiveArrayLayouts.uLongArray(4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ext"), value.ext)
                },
            )

        public fun typeLayout(): StructTypeLayout<Kevent> = TYPE_LAYOUT

        public operator fun invoke(
            ident: UintptrT,
            filter: CShort,
            flags: CUshort,
            fflags: CUint,
            data: Long,
            udata: MutPtr,
            ext: ULongArray,
        ): Kevent =
            Kevent(
                ident = ident,
                filter = filter,
                flags = flags,
                fflags = fflags,
                data = data,
                udataCtorArg = udata,
                ext = ext,
            )
    }
}

public open class KvmPage(
    public var kpVersion: io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.UInt,
    public var kpPaddr: KpaddrT,
    public var kpKmapVaddr: KvaddrT,
    public var kpDmapVaddr: KvaddrT,
    public var kpProt: VmProtT,
    public var kpOffset: OffT,
    public var kpLen: SizeT,
) {
    public open fun clone(): KvmPage = KvmPage(kpVersion, kpPaddr, kpKmapVaddr, kpDmapVaddr, kpProt, kpOffset, kpLen)

    override fun toString(): String = "kvm_page { kp_version: $kpVersion, kp_paddr: $kpPaddr, kp_kmap_vaddr: $kpKmapVaddr, kp_dmap_vaddr: $kpDmapVaddr, kp_prot: $kpProt, kp_offset: $kpOffset, kp_len: $kpLen }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<KvmPage> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "KvmPage",
                    fields =
                        listOf(
                            FieldSpec("kpVersion", 4L, 4L),
                            FieldSpec("kpPaddr", 8L, 8L),
                            FieldSpec("kpKmapVaddr", 8L, 8L),
                            FieldSpec("kpDmapVaddr", 8L, 8L),
                            FieldSpec("kpProt", 1L, 1L),
                            FieldSpec("kpOffset", 8L, 8L),
                            FieldSpec("kpLen", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    KvmPage(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kpLen")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.kpVersion)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.kpPaddr)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.kpKmapVaddr)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.kpDmapVaddr)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 32L, value.kpProt)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.kpOffset)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kpLen"), value.kpLen)
                },
            )

        public fun typeLayout(): StructTypeLayout<KvmPage> = TYPE_LAYOUT
    }
}

public open class CAnonymousDomainset(
    public var priv: MutableList<CUlong>,
) {
    public open fun clone(): CAnonymousDomainset = CAnonymousDomainset(priv.toMutableList())

    override fun toString(): String = "__c_anonymous_domainset { _priv: $priv }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousDomainset> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousDomainset",
                    fields =
                        listOf(
                            FieldSpec("priv", ((4).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousDomainset(
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priv")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priv"), value.priv)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousDomainset> = TYPE_LAYOUT
    }
}

public open class KinfoProc internal constructor(
    /**
     * Size of this structure.
     */
    public var kiStructsize: CInt,
    /**
     * Reserved: layout identifier.
     */
    public var kiLayout: CInt,
    kiArgsCtorArg: MutPtr,
    kiPaddrCtorArg: MutPtr,
    kiAddrCtorArg: MutPtr,
    kiTracepCtorArg: MutPtr,
    kiTextvpCtorArg: MutPtr,
    kiFdCtorArg: MutPtr,
    kiVmspaceCtorArg: MutPtr,
    kiWchanCtorArg: ConstPtr,
    /**
     * Process identifier.
     */
    public var kiPid: PidT,
    /**
     * Parent process ID.
     */
    public var kiPpid: PidT,
    /**
     * Process group ID.
     */
    public var kiPgid: PidT,
    /**
     * tty process group ID.
     */
    public var kiTpgid: PidT,
    /**
     * Process session ID.
     */
    public var kiSid: PidT,
    /**
     * Terminal session ID.
     */
    public var kiTsid: PidT,
    /**
     * Job control counter.
     */
    public var kiJobc: CShort,
    /**
     * Unused (just here for alignment).
     */
    public var kiSpareShort1: CShort,
    /**
     * Controlling tty dev.
     */
    public var kiTdevFreebsd11: UInt,
    /**
     * Signals arrived but not delivered.
     */
    public var kiSiglist: SigsetT,
    /**
     * Current signal mask.
     */
    public var kiSigmask: SigsetT,
    /**
     * Signals being ignored.
     */
    public var kiSigignore: SigsetT,
    /**
     * Signals being caught by user.
     */
    public var kiSigcatch: SigsetT,
    /**
     * Effective user ID.
     */
    public var kiUid: UidT,
    /**
     * Real user ID.
     */
    public var kiRuid: UidT,
    /**
     * Saved effective user ID.
     */
    public var kiSvuid: UidT,
    /**
     * Real group ID.
     */
    public var kiRgid: GidT,
    /**
     * Saved effective group ID.
     */
    public var kiSvgid: GidT,
    /**
     * Number of groups.
     */
    public var kiNgroups: CShort,
    /**
     * Unused (just here for alignment).
     */
    public var kiSpareShort2: CShort,
    /**
     * Groups.
     */
    public var kiGroups: UIntArray,
    /**
     * Virtual size.
     */
    public var kiSize: VmSizeT,
    /**
     * Current resident set size in pages.
     */
    public var kiRssize: SegszT,
    /**
     * Resident set size before last swap.
     */
    public var kiSwrss: SegszT,
    /**
     * Text size (pages) Note.
     */
    public var kiTsize: SegszT,
    /**
     * Data size (pages) Note.
     */
    public var kiDsize: SegszT,
    /**
     * Stack size (pages).
     */
    public var kiSsize: SegszT,
    /**
     * Exit status for wait & stop signal.
     */
    public var kiXstat: io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.UShort,
    /**
     * Accounting flags.
     */
    public var kiAcflag: io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.UShort,
    /**
     * %cpu for process during `kiSwtime`.
     */
    public var kiPctcpu: FixptT,
    /**
     * Time averaged value of `kiCpticks`.
     */
    public var kiEstcpu: io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.UInt,
    /**
     * Time since last blocked.
     */
    public var kiSlptime: io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.UInt,
    /**
     * Time swapped in or out.
     */
    public var kiSwtime: io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.UInt,
    /**
     * Number of copy-on-write faults.
     */
    public var kiCow: io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.UInt,
    /**
     * Real time in microsec.
     */
    public var kiRuntime: ULong,
    /**
     * Starting time.
     */
    public var kiStart: Timeval,
    /**
     * Time used by process children.
     */
    public var kiChildtime: Timeval,
    /**
     * P_* flags.
     */
    public var kiFlag: CLong,
    /**
     * KI_* flags (below).
     */
    public var kiKiflag: CLong,
    /**
     * Kernel trace points.
     */
    public var kiTraceflag: CInt,
    /**
     * S* process status.
     */
    public var kiStat: CChar,
    /**
     * Process "nice" value.
     */
    public var kiNice: Byte,
    // signed char
    /**
     * Process lock (prevent swap) count.
     */
    public var kiLock: CChar,
    /**
     * Run queue index.
     */
    public var kiRqindex: CChar,
    /**
     * Which cpu we are on.
     */
    public var kiOncpuOld: CUchar,
    /**
     * Last cpu we were on.
     */
    public var kiLastcpuOld: CUchar,
    /**
     * Thread name.
     */
    public var kiTdname: MutableList<CChar>,
    /**
     * Wchan message.
     */
    public var kiWmesg: MutableList<CChar>,
    /**
     * Setlogin name.
     */
    public var kiLogin: MutableList<CChar>,
    /**
     * Lock name.
     */
    public var kiLockname: MutableList<CChar>,
    /**
     * Command name.
     */
    public var kiComm: MutableList<CChar>,
    /**
     * Emulation name.
     */
    public var kiEmul: MutableList<CChar>,
    /**
     * Login class.
     */
    public var kiLoginclass: MutableList<CChar>,
    /**
     * More thread name.
     */
    public var kiMoretdname: MutableList<CChar>,
    /**
     * Spare string space.
     */
    public var kiSparestrings: List<MutableList<CChar>>,
    // little Note to allow PartialEq
    /**
     * Spare room for growth.
     */
    public var kiSpareints: MutableList<CInt>,
    /**
     * Controlling tty dev.
     */
    public var kiTdev: ULong,
    /**
     * Which cpu we are on.
     */
    public var kiOncpu: CInt,
    /**
     * Last cpu we were on.
     */
    public var kiLastcpu: CInt,
    /**
     * PID of tracing process.
     */
    public var kiTracer: CInt,
    /**
     * P2_* flags.
     */
    public var kiFlag2: CInt,
    /**
     * Default FIB number.
     */
    public var kiFibnum: CInt,
    /**
     * Credential flags.
     */
    public var kiCrFlags: io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.UInt,
    /**
     * Process jail ID.
     */
    public var kiJid: CInt,
    /**
     * Number of threads in total.
     */
    public var kiNumthreads: CInt,
    /**
     * Thread ID.
     */
    public var kiTid: LwpidT,
    /**
     * Process priority.
     */
    public var kiPri: Priority,
    /**
     * Process rusage statistics.
     */
    public var kiRusage: Rusage,
    /**
     * rusage of children processes.
     */
    public var kiRusageCh: Rusage,
    kiPcbCtorArg: MutPtr,
    kiKstackCtorArg: MutPtr,
    kiUdataCtorArg: MutPtr,
    kiTdaddrCtorArg: MutPtr,
    kiPdCtorArg: MutPtr,
    kiUerrmsgCtorArg: MutPtr,
    kiSpareptrsCtorArg: List<MutPtr>,
    public var kiSparelongs: MutableList<CLong>,
    /**
     * PS_* flags.
     */
    public var kiSflag: CLong,
    /**
     * kthread flag.
     */
    public var kiTdflags: CLong,
) {
    /**
     * Address of command arguments.
     */
    public var kiArgs: MutPtr = kiArgsCtorArg
        internal set

    // This is normally "struct proc".

    /**
     * Address of proc.
     */
    public var kiPaddr: MutPtr = kiPaddrCtorArg
        internal set

    // This is normally "struct user".

    /**
     * Kernel virtual address of u-area.
     */
    public var kiAddr: MutPtr = kiAddrCtorArg
        internal set

    // This is normally "struct vnode".

    /**
     * Pointer to trace file.
     */
    public var kiTracep: MutPtr = kiTracepCtorArg
        internal set

    // This is normally "struct vnode".

    /**
     * Pointer to executable file.
     */
    public var kiTextvp: MutPtr = kiTextvpCtorArg
        internal set

    /**
     * Pointer to open file info.
     */
    public var kiFd: MutPtr = kiFdCtorArg
        internal set

    // This is normally "struct vmspace".

    /**
     * Pointer to kernel vmspace struct.
     */
    public var kiVmspace: MutPtr = kiVmspaceCtorArg
        internal set

    /**
     * Sleep address.
     */
    public var kiWchan: ConstPtr = kiWchanCtorArg
        internal set

    // This is normally "struct pcb".

    /**
     * Kernel virtual addr of pcb.
     */
    public var kiPcb: MutPtr = kiPcbCtorArg
        internal set

    /**
     * Kernel virtual addr of stack.
     */
    public var kiKstack: MutPtr = kiKstackCtorArg
        internal set

    /**
     * User convenience pointer.
     */
    public var kiUdata: MutPtr = kiUdataCtorArg
        internal set

    // This is normally "struct thread".
    public var kiTdaddr: MutPtr = kiTdaddrCtorArg
        internal set

    // This is normally "struct pwddesc".

    /**
     * Pointer to process paths info.
     */
    public var kiPd: MutPtr = kiPdCtorArg
        internal set

    /**
     * Address of the ext err msg place
     */
    public var kiUerrmsg: MutPtr = kiUerrmsgCtorArg
        internal set

    public var kiSpareptrs: List<MutPtr> = kiSpareptrsCtorArg
        internal set

    public open fun clone(): KinfoProc = KinfoProc(kiStructsize, kiLayout, kiArgs, kiPaddr, kiAddr, kiTracep, kiTextvp, kiFd, kiVmspace, kiWchan, kiPid, kiPpid, kiPgid, kiTpgid, kiSid, kiTsid, kiJobc, kiSpareShort1, kiTdevFreebsd11, kiSiglist, kiSigmask, kiSigignore, kiSigcatch, kiUid, kiRuid, kiSvuid, kiRgid, kiSvgid, kiNgroups, kiSpareShort2, kiGroups.copyOf(), kiSize, kiRssize, kiSwrss, kiTsize, kiDsize, kiSsize, kiXstat, kiAcflag, kiPctcpu, kiEstcpu, kiSlptime, kiSwtime, kiCow, kiRuntime, kiStart, kiChildtime, kiFlag, kiKiflag, kiTraceflag, kiStat, kiNice, kiLock, kiRqindex, kiOncpuOld, kiLastcpuOld, kiTdname.toMutableList(), kiWmesg.toMutableList(), kiLogin.toMutableList(), kiLockname.toMutableList(), kiComm.toMutableList(), kiEmul.toMutableList(), kiLoginclass.toMutableList(), kiMoretdname.toMutableList(), kiSparestrings, kiSpareints.toMutableList(), kiTdev, kiOncpu, kiLastcpu, kiTracer, kiFlag2, kiFibnum, kiCrFlags, kiJid, kiNumthreads, kiTid, kiPri, kiRusage, kiRusageCh, kiPcb, kiKstack, kiUdata, kiTdaddr, kiPd, kiUerrmsg, kiSpareptrs, kiSparelongs.toMutableList(), kiSflag, kiTdflags)

    override fun toString(): String = "kinfo_proc { ki_structsize: $kiStructsize, ki_layout: $kiLayout, ki_args: $kiArgs, ki_paddr: $kiPaddr, ki_addr: $kiAddr, ki_tracep: $kiTracep, ki_textvp: $kiTextvp, ki_fd: $kiFd, ki_vmspace: $kiVmspace, ki_wchan: $kiWchan, ki_pid: $kiPid, ki_ppid: $kiPpid, ki_pgid: $kiPgid, ki_tpgid: $kiTpgid, ki_sid: $kiSid, ki_tsid: $kiTsid, ki_jobc: $kiJobc, ki_spare_short1: $kiSpareShort1, ki_tdev_freebsd11: $kiTdevFreebsd11, ki_siglist: $kiSiglist, ki_sigmask: $kiSigmask, ki_sigignore: $kiSigignore, ki_sigcatch: $kiSigcatch, ki_uid: $kiUid, ki_ruid: $kiRuid, ki_svuid: $kiSvuid, ki_rgid: $kiRgid, ki_svgid: $kiSvgid, ki_ngroups: $kiNgroups, ki_spare_short2: $kiSpareShort2, ki_groups: ${kiGroups.asList()}, ki_size: $kiSize, ki_rssize: $kiRssize, ki_swrss: $kiSwrss, ki_tsize: $kiTsize, ki_dsize: $kiDsize, ki_ssize: $kiSsize, ki_xstat: $kiXstat, ki_acflag: $kiAcflag, ki_pctcpu: $kiPctcpu, ki_estcpu: $kiEstcpu, ki_slptime: $kiSlptime, ki_swtime: $kiSwtime, ki_cow: $kiCow, ki_runtime: $kiRuntime, ki_start: $kiStart, ki_childtime: $kiChildtime, ki_flag: $kiFlag, ki_kiflag: $kiKiflag, ki_traceflag: $kiTraceflag, ki_stat: $kiStat, ki_nice: $kiNice, ki_lock: $kiLock, ki_rqindex: $kiRqindex, ki_oncpu_old: $kiOncpuOld, ki_lastcpu_old: $kiLastcpuOld, ki_tdname: $kiTdname, ki_wmesg: $kiWmesg, ki_login: $kiLogin, ki_lockname: $kiLockname, ki_comm: $kiComm, ki_emul: $kiEmul, ki_loginclass: $kiLoginclass, ki_moretdname: $kiMoretdname, ki_sparestrings: $kiSparestrings, ki_spareints: $kiSpareints, ki_tdev: $kiTdev, ki_oncpu: $kiOncpu, ki_lastcpu: $kiLastcpu, ki_tracer: $kiTracer, ki_flag2: $kiFlag2, ki_fibnum: $kiFibnum, ki_cr_flags: $kiCrFlags, ki_jid: $kiJid, ki_numthreads: $kiNumthreads, ki_tid: $kiTid, ki_pri: $kiPri, ki_rusage: $kiRusage, ki_rusage_ch: $kiRusageCh, ki_pcb: $kiPcb, ki_kstack: $kiKstack, ki_udata: $kiUdata, ki_tdaddr: $kiTdaddr, ki_pd: $kiPd, ki_uerrmsg: $kiUerrmsg, ki_spareptrs: $kiSpareptrs, ki_sparelongs: $kiSparelongs, ki_sflag: $kiSflag, ki_tdflags: $kiTdflags }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<KinfoProc> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "KinfoProc",
                    fields =
                        listOf(
                            FieldSpec("kiStructsize", 4L, 4L),
                            FieldSpec("kiLayout", 4L, 4L),
                            FieldSpec("kiArgs", 8L, 8L),
                            FieldSpec("kiPaddr", 8L, 8L),
                            FieldSpec("kiAddr", 8L, 8L),
                            FieldSpec("kiTracep", 8L, 8L),
                            FieldSpec("kiTextvp", 8L, 8L),
                            FieldSpec("kiFd", 8L, 8L),
                            FieldSpec("kiVmspace", 8L, 8L),
                            FieldSpec("kiWchan", 8L, 8L),
                            FieldSpec("kiPid", 4L, 4L),
                            FieldSpec("kiPpid", 4L, 4L),
                            FieldSpec("kiPgid", 4L, 4L),
                            FieldSpec("kiTpgid", 4L, 4L),
                            FieldSpec("kiSid", 4L, 4L),
                            FieldSpec("kiTsid", 4L, 4L),
                            FieldSpec("kiJobc", 2L, 2L),
                            FieldSpec("kiSpareShort1", 2L, 2L),
                            FieldSpec("kiTdevFreebsd11", 4L, 4L),
                            FieldSpec("kiSiglist", SigsetT.typeLayout().sizeBytes, SigsetT.typeLayout().alignBytes),
                            FieldSpec("kiSigmask", SigsetT.typeLayout().sizeBytes, SigsetT.typeLayout().alignBytes),
                            FieldSpec("kiSigignore", SigsetT.typeLayout().sizeBytes, SigsetT.typeLayout().alignBytes),
                            FieldSpec("kiSigcatch", SigsetT.typeLayout().sizeBytes, SigsetT.typeLayout().alignBytes),
                            FieldSpec("kiUid", 4L, 4L),
                            FieldSpec("kiRuid", 4L, 4L),
                            FieldSpec("kiSvuid", 4L, 4L),
                            FieldSpec("kiRgid", 4L, 4L),
                            FieldSpec("kiSvgid", 4L, 4L),
                            FieldSpec("kiNgroups", 2L, 2L),
                            FieldSpec("kiSpareShort2", 2L, 2L),
                            FieldSpec("kiGroups", ((KI_NGROUPS).toLong() * (PrimitiveLayouts.U32).strideBytes), 4L),
                            FieldSpec("kiSize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("kiRssize", PrimitiveLayouts.ISIZE.sizeBytes, PrimitiveLayouts.ISIZE.alignBytes),
                            FieldSpec("kiSwrss", PrimitiveLayouts.ISIZE.sizeBytes, PrimitiveLayouts.ISIZE.alignBytes),
                            FieldSpec("kiTsize", PrimitiveLayouts.ISIZE.sizeBytes, PrimitiveLayouts.ISIZE.alignBytes),
                            FieldSpec("kiDsize", PrimitiveLayouts.ISIZE.sizeBytes, PrimitiveLayouts.ISIZE.alignBytes),
                            FieldSpec("kiSsize", PrimitiveLayouts.ISIZE.sizeBytes, PrimitiveLayouts.ISIZE.alignBytes),
                            FieldSpec("kiXstat", 2L, 2L),
                            FieldSpec("kiAcflag", 2L, 2L),
                            FieldSpec("kiPctcpu", 4L, 4L),
                            FieldSpec("kiEstcpu", 4L, 4L),
                            FieldSpec("kiSlptime", 4L, 4L),
                            FieldSpec("kiSwtime", 4L, 4L),
                            FieldSpec("kiCow", 4L, 4L),
                            FieldSpec("kiRuntime", 8L, 8L),
                            FieldSpec("kiStart", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("kiChildtime", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("kiFlag", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("kiKiflag", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("kiTraceflag", 4L, 4L),
                            FieldSpec("kiStat", 1L, 1L),
                            FieldSpec("kiNice", 1L, 1L),
                            FieldSpec("kiLock", 1L, 1L),
                            FieldSpec("kiRqindex", 1L, 1L),
                            FieldSpec("kiOncpuOld", 1L, 1L),
                            FieldSpec("kiLastcpuOld", 1L, 1L),
                            FieldSpec("kiTdname", ((TDNAMLEN + 1u).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("kiWmesg", ((WMESGLEN + 1u).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("kiLogin", ((LOGNAMELEN + 1u).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("kiLockname", ((LOCKNAMELEN + 1u).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("kiComm", ((COMMLEN + 1u).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("kiEmul", ((KI_EMULNAMELEN + 1u).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("kiLoginclass", ((LOGINCLASSLEN + 1u).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("kiMoretdname", ((MAXCOMLEN - TDNAMLEN + 1u).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("kiSparestrings", 46L, 1L),
                            FieldSpec("kiSpareints", ((KI_NSPARE_INT).toLong() * (PrimitiveLayouts.C_INT).strideBytes), 4L),
                            FieldSpec("kiTdev", 8L, 8L),
                            FieldSpec("kiOncpu", 4L, 4L),
                            FieldSpec("kiLastcpu", 4L, 4L),
                            FieldSpec("kiTracer", 4L, 4L),
                            FieldSpec("kiFlag2", 4L, 4L),
                            FieldSpec("kiFibnum", 4L, 4L),
                            FieldSpec("kiCrFlags", 4L, 4L),
                            FieldSpec("kiJid", 4L, 4L),
                            FieldSpec("kiNumthreads", 4L, 4L),
                            FieldSpec("kiTid", 4L, 4L),
                            FieldSpec("kiPri", Priority.typeLayout().sizeBytes, Priority.typeLayout().alignBytes),
                            FieldSpec("kiRusage", Rusage.typeLayout().sizeBytes, Rusage.typeLayout().alignBytes),
                            FieldSpec("kiRusageCh", Rusage.typeLayout().sizeBytes, Rusage.typeLayout().alignBytes),
                            FieldSpec("kiPcb", 8L, 8L),
                            FieldSpec("kiKstack", 8L, 8L),
                            FieldSpec("kiUdata", 8L, 8L),
                            FieldSpec("kiTdaddr", 8L, 8L),
                            FieldSpec("kiPd", 8L, 8L),
                            FieldSpec("kiUerrmsg", 8L, 8L),
                            FieldSpec("kiSpareptrs", ((KI_NSPARE_PTR).toLong() * (PrimitiveLayouts.mutPtrLayout(64)).strideBytes), 8L),
                            FieldSpec("kiSparelongs", ((KI_NSPARE_LONG).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("kiSflag", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("kiTdflags", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    KinfoProc(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 48L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 56L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 64L),
                        (PrimitiveLayouts.I32).readNative(addr + 72L),
                        (PrimitiveLayouts.I32).readNative(addr + 76L),
                        (PrimitiveLayouts.I32).readNative(addr + 80L),
                        (PrimitiveLayouts.I32).readNative(addr + 84L),
                        (PrimitiveLayouts.I32).readNative(addr + 88L),
                        (PrimitiveLayouts.I32).readNative(addr + 92L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 96L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 98L),
                        (PrimitiveLayouts.U32).readNative(addr + 100L),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSiglist")),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSigmask")),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSigignore")),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSigcatch")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiUid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiRuid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSvuid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiRgid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSvgid")),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiNgroups")),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSpareShort2")),
                        (PrimitiveArrayLayouts.uIntArray(KI_NGROUPS.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiGroups")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSize")),
                        (PrimitiveLayouts.ISIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiRssize")),
                        (PrimitiveLayouts.ISIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSwrss")),
                        (PrimitiveLayouts.ISIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiTsize")),
                        (PrimitiveLayouts.ISIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiDsize")),
                        (PrimitiveLayouts.ISIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSsize")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiXstat")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiAcflag")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiPctcpu")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiEstcpu")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSlptime")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSwtime")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiCow")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiRuntime")),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiStart")),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiChildtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiFlag")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiKiflag")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiTraceflag")),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiStat")),
                        (PrimitiveLayouts.I8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiNice")),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiLock")),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiRqindex")),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiOncpuOld")),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiLastcpuOld")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (TDNAMLEN + 1u).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiTdname")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (WMESGLEN + 1u).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiWmesg")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (LOGNAMELEN + 1u).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiLogin")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (LOCKNAMELEN + 1u).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiLockname")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (COMMLEN + 1u).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiComm")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (KI_EMULNAMELEN + 1u).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiEmul")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (LOGINCLASSLEN + 1u).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiLoginclass")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (MAXCOMLEN - TDNAMLEN + 1u).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiMoretdname")).toMutableList(),
                        (fixedListTypeLayout(fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 23), 2)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSparestrings")).map { it.toMutableList() },
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, KI_NSPARE_INT.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSpareints")).toMutableList(),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiTdev")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiOncpu")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiLastcpu")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiTracer")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiFlag2")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiFibnum")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiCrFlags")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiJid")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiNumthreads")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiTid")),
                        (Priority.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiPri")),
                        (Rusage.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiRusage")),
                        (Rusage.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiRusageCh")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiPcb")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiKstack")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiUdata")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiTdaddr")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiPd")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiUerrmsg")),
                        (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), KI_NSPARE_PTR.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSpareptrs")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, KI_NSPARE_LONG.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSparelongs")).toMutableList(),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSflag")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiTdflags")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.kiStructsize)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.kiLayout)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.kiArgs)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.kiPaddr)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.kiAddr)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.kiTracep)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.kiTextvp)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 48L, value.kiFd)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 56L, value.kiVmspace)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 64L, value.kiWchan)
                    (PrimitiveLayouts.I32).writeNative(addr + 72L, value.kiPid)
                    (PrimitiveLayouts.I32).writeNative(addr + 76L, value.kiPpid)
                    (PrimitiveLayouts.I32).writeNative(addr + 80L, value.kiPgid)
                    (PrimitiveLayouts.I32).writeNative(addr + 84L, value.kiTpgid)
                    (PrimitiveLayouts.I32).writeNative(addr + 88L, value.kiSid)
                    (PrimitiveLayouts.I32).writeNative(addr + 92L, value.kiTsid)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 96L, value.kiJobc)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 98L, value.kiSpareShort1)
                    (PrimitiveLayouts.U32).writeNative(addr + 100L, value.kiTdevFreebsd11)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSiglist"), value.kiSiglist)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSigmask"), value.kiSigmask)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSigignore"), value.kiSigignore)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSigcatch"), value.kiSigcatch)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiUid"), value.kiUid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiRuid"), value.kiRuid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSvuid"), value.kiSvuid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiRgid"), value.kiRgid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSvgid"), value.kiSvgid)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiNgroups"), value.kiNgroups)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSpareShort2"), value.kiSpareShort2)
                    (PrimitiveArrayLayouts.uIntArray(KI_NGROUPS.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiGroups"), value.kiGroups)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSize"), value.kiSize)
                    (PrimitiveLayouts.ISIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiRssize"), value.kiRssize)
                    (PrimitiveLayouts.ISIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSwrss"), value.kiSwrss)
                    (PrimitiveLayouts.ISIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiTsize"), value.kiTsize)
                    (PrimitiveLayouts.ISIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiDsize"), value.kiDsize)
                    (PrimitiveLayouts.ISIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSsize"), value.kiSsize)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiXstat"), value.kiXstat)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiAcflag"), value.kiAcflag)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiPctcpu"), value.kiPctcpu)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiEstcpu"), value.kiEstcpu)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSlptime"), value.kiSlptime)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSwtime"), value.kiSwtime)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiCow"), value.kiCow)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiRuntime"), value.kiRuntime)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiStart"), value.kiStart)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiChildtime"), value.kiChildtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiFlag"), value.kiFlag)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiKiflag"), value.kiKiflag)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiTraceflag"), value.kiTraceflag)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiStat"), value.kiStat)
                    (PrimitiveLayouts.I8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiNice"), value.kiNice)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiLock"), value.kiLock)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiRqindex"), value.kiRqindex)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiOncpuOld"), value.kiOncpuOld)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiLastcpuOld"), value.kiLastcpuOld)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (TDNAMLEN + 1u).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiTdname"), value.kiTdname)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (WMESGLEN + 1u).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiWmesg"), value.kiWmesg)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (LOGNAMELEN + 1u).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiLogin"), value.kiLogin)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (LOCKNAMELEN + 1u).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiLockname"), value.kiLockname)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (COMMLEN + 1u).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiComm"), value.kiComm)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (KI_EMULNAMELEN + 1u).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiEmul"), value.kiEmul)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (LOGINCLASSLEN + 1u).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiLoginclass"), value.kiLoginclass)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (MAXCOMLEN - TDNAMLEN + 1u).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiMoretdname"), value.kiMoretdname)
                    (fixedListTypeLayout(fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 23), 2)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSparestrings"), value.kiSparestrings)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, KI_NSPARE_INT.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSpareints"), value.kiSpareints)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiTdev"), value.kiTdev)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiOncpu"), value.kiOncpu)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiLastcpu"), value.kiLastcpu)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiTracer"), value.kiTracer)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiFlag2"), value.kiFlag2)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiFibnum"), value.kiFibnum)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiCrFlags"), value.kiCrFlags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiJid"), value.kiJid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiNumthreads"), value.kiNumthreads)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiTid"), value.kiTid)
                    (Priority.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiPri"), value.kiPri)
                    (Rusage.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiRusage"), value.kiRusage)
                    (Rusage.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiRusageCh"), value.kiRusageCh)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiPcb"), value.kiPcb)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiKstack"), value.kiKstack)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiUdata"), value.kiUdata)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiTdaddr"), value.kiTdaddr)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiPd"), value.kiPd)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiUerrmsg"), value.kiUerrmsg)
                    (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), KI_NSPARE_PTR.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSpareptrs"), value.kiSpareptrs)
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, KI_NSPARE_LONG.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSparelongs"), value.kiSparelongs)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiSflag"), value.kiSflag)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kiTdflags"), value.kiTdflags)
                },
            )

        public fun typeLayout(): StructTypeLayout<KinfoProc> = TYPE_LAYOUT

        public operator fun invoke(
            kiStructsize: CInt,
            kiLayout: CInt,
            kiArgs: MutPtr,
            kiPaddr: MutPtr,
            kiAddr: MutPtr,
            kiTracep: MutPtr,
            kiTextvp: MutPtr,
            kiFd: MutPtr,
            kiVmspace: MutPtr,
            kiWchan: ConstPtr,
            kiPid: PidT,
            kiPpid: PidT,
            kiPgid: PidT,
            kiTpgid: PidT,
            kiSid: PidT,
            kiTsid: PidT,
            kiJobc: CShort,
            kiSpareShort1: CShort,
            kiTdevFreebsd11: UInt,
            kiSiglist: SigsetT,
            kiSigmask: SigsetT,
            kiSigignore: SigsetT,
            kiSigcatch: SigsetT,
            kiUid: UidT,
            kiRuid: UidT,
            kiSvuid: UidT,
            kiRgid: GidT,
            kiSvgid: GidT,
            kiNgroups: CShort,
            kiSpareShort2: CShort,
            kiGroups: UIntArray,
            kiSize: VmSizeT,
            kiRssize: SegszT,
            kiSwrss: SegszT,
            kiTsize: SegszT,
            kiDsize: SegszT,
            kiSsize: SegszT,
            kiXstat: io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.UShort,
            kiAcflag: io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.UShort,
            kiPctcpu: FixptT,
            kiEstcpu: io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.UInt,
            kiSlptime: io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.UInt,
            kiSwtime: io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.UInt,
            kiCow: io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.UInt,
            kiRuntime: ULong,
            kiStart: Timeval,
            kiChildtime: Timeval,
            kiFlag: CLong,
            kiKiflag: CLong,
            kiTraceflag: CInt,
            kiStat: CChar,
            kiNice: Byte,
            kiLock: CChar,
            kiRqindex: CChar,
            kiOncpuOld: CUchar,
            kiLastcpuOld: CUchar,
            kiTdname: MutableList<CChar>,
            kiWmesg: MutableList<CChar>,
            kiLogin: MutableList<CChar>,
            kiLockname: MutableList<CChar>,
            kiComm: MutableList<CChar>,
            kiEmul: MutableList<CChar>,
            kiLoginclass: MutableList<CChar>,
            kiMoretdname: MutableList<CChar>,
            kiSparestrings: List<MutableList<CChar>>,
            kiSpareints: MutableList<CInt>,
            kiTdev: ULong,
            kiOncpu: CInt,
            kiLastcpu: CInt,
            kiTracer: CInt,
            kiFlag2: CInt,
            kiFibnum: CInt,
            kiCrFlags: io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.UInt,
            kiJid: CInt,
            kiNumthreads: CInt,
            kiTid: LwpidT,
            kiPri: Priority,
            kiRusage: Rusage,
            kiRusageCh: Rusage,
            kiPcb: MutPtr,
            kiKstack: MutPtr,
            kiUdata: MutPtr,
            kiTdaddr: MutPtr,
            kiPd: MutPtr,
            kiUerrmsg: MutPtr,
            kiSpareptrs: List<MutPtr>,
            kiSparelongs: MutableList<CLong>,
            kiSflag: CLong,
            kiTdflags: CLong,
        ): KinfoProc =
            KinfoProc(
                kiStructsize = kiStructsize,
                kiLayout = kiLayout,
                kiArgsCtorArg = kiArgs,
                kiPaddrCtorArg = kiPaddr,
                kiAddrCtorArg = kiAddr,
                kiTracepCtorArg = kiTracep,
                kiTextvpCtorArg = kiTextvp,
                kiFdCtorArg = kiFd,
                kiVmspaceCtorArg = kiVmspace,
                kiWchanCtorArg = kiWchan,
                kiPid = kiPid,
                kiPpid = kiPpid,
                kiPgid = kiPgid,
                kiTpgid = kiTpgid,
                kiSid = kiSid,
                kiTsid = kiTsid,
                kiJobc = kiJobc,
                kiSpareShort1 = kiSpareShort1,
                kiTdevFreebsd11 = kiTdevFreebsd11,
                kiSiglist = kiSiglist,
                kiSigmask = kiSigmask,
                kiSigignore = kiSigignore,
                kiSigcatch = kiSigcatch,
                kiUid = kiUid,
                kiRuid = kiRuid,
                kiSvuid = kiSvuid,
                kiRgid = kiRgid,
                kiSvgid = kiSvgid,
                kiNgroups = kiNgroups,
                kiSpareShort2 = kiSpareShort2,
                kiGroups = kiGroups,
                kiSize = kiSize,
                kiRssize = kiRssize,
                kiSwrss = kiSwrss,
                kiTsize = kiTsize,
                kiDsize = kiDsize,
                kiSsize = kiSsize,
                kiXstat = kiXstat,
                kiAcflag = kiAcflag,
                kiPctcpu = kiPctcpu,
                kiEstcpu = kiEstcpu,
                kiSlptime = kiSlptime,
                kiSwtime = kiSwtime,
                kiCow = kiCow,
                kiRuntime = kiRuntime,
                kiStart = kiStart,
                kiChildtime = kiChildtime,
                kiFlag = kiFlag,
                kiKiflag = kiKiflag,
                kiTraceflag = kiTraceflag,
                kiStat = kiStat,
                kiNice = kiNice,
                kiLock = kiLock,
                kiRqindex = kiRqindex,
                kiOncpuOld = kiOncpuOld,
                kiLastcpuOld = kiLastcpuOld,
                kiTdname = kiTdname,
                kiWmesg = kiWmesg,
                kiLogin = kiLogin,
                kiLockname = kiLockname,
                kiComm = kiComm,
                kiEmul = kiEmul,
                kiLoginclass = kiLoginclass,
                kiMoretdname = kiMoretdname,
                kiSparestrings = kiSparestrings,
                kiSpareints = kiSpareints,
                kiTdev = kiTdev,
                kiOncpu = kiOncpu,
                kiLastcpu = kiLastcpu,
                kiTracer = kiTracer,
                kiFlag2 = kiFlag2,
                kiFibnum = kiFibnum,
                kiCrFlags = kiCrFlags,
                kiJid = kiJid,
                kiNumthreads = kiNumthreads,
                kiTid = kiTid,
                kiPri = kiPri,
                kiRusage = kiRusage,
                kiRusageCh = kiRusageCh,
                kiPcbCtorArg = kiPcb,
                kiKstackCtorArg = kiKstack,
                kiUdataCtorArg = kiUdata,
                kiTdaddrCtorArg = kiTdaddr,
                kiPdCtorArg = kiPd,
                kiUerrmsgCtorArg = kiUerrmsg,
                kiSpareptrsCtorArg = kiSpareptrs,
                kiSparelongs = kiSparelongs,
                kiSflag = kiSflag,
                kiTdflags = kiTdflags,
            )
    }
}

public open class Stat(
    public var stDev: DevT,
    public var stIno: InoT,
    public var stNlink: NlinkT,
    public var stMode: ModeT,
    public var stPadding0: Short,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stPadding1: Int,
    public var stRdev: DevT,
    public var stAtime: TimeT,
    public var stAtimeNsec: CLong,
    public var stMtime: TimeT,
    public var stMtimeNsec: CLong,
    public var stCtime: TimeT,
    public var stCtimeNsec: CLong,
    public var stBirthtime: TimeT,
    public var stBirthtimeNsec: CLong,
    public var stSize: OffT,
    public var stBlocks: BlkcntT,
    public var stBlksize: BlksizeT,
    public var stFlags: FflagsT,
    public var stGen: ULong,
    public var stFilerev: ULong,
    public var stSpare: ULongArray,
) {
    public open fun clone(): Stat = Stat(stDev, stIno, stNlink, stMode, stPadding0, stUid, stGid, stPadding1, stRdev, stAtime, stAtimeNsec, stMtime, stMtimeNsec, stCtime, stCtimeNsec, stBirthtime, stBirthtimeNsec, stSize, stBlocks, stBlksize, stFlags, stGen, stFilerev, stSpare.copyOf())

    override fun toString(): String = "stat { st_dev: $stDev, st_ino: $stIno, st_nlink: $stNlink, st_mode: $stMode, st_padding0: $stPadding0, st_uid: $stUid, st_gid: $stGid, st_padding1: $stPadding1, st_rdev: $stRdev, st_atime: $stAtime, st_atime_nsec: $stAtimeNsec, st_mtime: $stMtime, st_mtime_nsec: $stMtimeNsec, st_ctime: $stCtime, st_ctime_nsec: $stCtimeNsec, st_birthtime: $stBirthtime, st_birthtime_nsec: $stBirthtimeNsec, st_size: $stSize, st_blocks: $stBlocks, st_blksize: $stBlksize, st_flags: $stFlags, st_gen: $stGen, st_filerev: $stFilerev, st_spare: ${stSpare.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stDev", 8L, 8L),
                            FieldSpec("stIno", 8L, 8L),
                            FieldSpec("stNlink", 8L, 8L),
                            FieldSpec("stMode", 2L, 2L),
                            FieldSpec("stPadding0", 2L, 2L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stPadding1", 4L, 4L),
                            FieldSpec("stRdev", 8L, 8L),
                            FieldSpec("stAtime", 8L, 8L),
                            FieldSpec("stAtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stBirthtime", 8L, 8L),
                            FieldSpec("stBirthtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stBlksize", 4L, 4L),
                            FieldSpec("stFlags", 4L, 4L),
                            FieldSpec("stGen", 8L, 8L),
                            FieldSpec("stFilerev", 8L, 8L),
                            FieldSpec("stSpare", 72L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 24L),
                        (PrimitiveLayouts.I16).readNative(addr + 26L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.I32).readNative(addr + 36L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBirthtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBirthtimeNsec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stFlags")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGen")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stFilerev")),
                        (PrimitiveArrayLayouts.uLongArray(9)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSpare")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.stIno)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.stNlink)
                    (PrimitiveLayouts.U16).writeNative(addr + 24L, value.stMode)
                    (PrimitiveLayouts.I16).writeNative(addr + 26L, value.stPadding0)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.stGid)
                    (PrimitiveLayouts.I32).writeNative(addr + 36L, value.stPadding1)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.stRdev)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.stAtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec"), value.stAtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime"), value.stMtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec"), value.stMtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime"), value.stCtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec"), value.stCtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBirthtime"), value.stBirthtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBirthtimeNsec"), value.stBirthtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize"), value.stSize)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks"), value.stBlocks)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize"), value.stBlksize)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stFlags"), value.stFlags)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGen"), value.stGen)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stFilerev"), value.stFilerev)
                    (PrimitiveArrayLayouts.uLongArray(9)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSpare"), value.stSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
    }
}

public open class Dirent(
    public var dFileno: InoT,
    public var dOff: OffT,
    public var dReclen: UShort,
    public var dType: UByte,
    public var dPad0: UByte,
    public var dNamlen: UShort,
    public var dPad1: UShort,
    public var dName: MutableList<CChar>,
) {
    public open fun clone(): Dirent = Dirent(dFileno, dOff, dReclen, dType, dPad0, dNamlen, dPad1, dName.toMutableList())

    override fun toString(): String = "dirent { d_fileno: $dFileno, d_off: $dOff, d_reclen: $dReclen, d_type: $dType, d_pad0: $dPad0, d_namlen: $dNamlen, d_pad1: $dPad1, d_name: $dName }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dirent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dirent",
                    fields =
                        listOf(
                            FieldSpec("dFileno", 8L, 8L),
                            FieldSpec("dOff", 8L, 8L),
                            FieldSpec("dReclen", 2L, 2L),
                            FieldSpec("dType", 1L, 1L),
                            FieldSpec("dPad0", 1L, 1L),
                            FieldSpec("dNamlen", 2L, 2L),
                            FieldSpec("dPad1", 2L, 2L),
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
                        (PrimitiveLayouts.U8).readNative(addr + 19L),
                        (PrimitiveLayouts.U16).readNative(addr + 20L),
                        (PrimitiveLayouts.U16).readNative(addr + 22L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).readNative(addr + 24L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dFileno)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.dOff)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.dReclen)
                    (PrimitiveLayouts.U8).writeNative(addr + 18L, value.dType)
                    (PrimitiveLayouts.U8).writeNative(addr + 19L, value.dPad0)
                    (PrimitiveLayouts.U16).writeNative(addr + 20L, value.dNamlen)
                    (PrimitiveLayouts.U16).writeNative(addr + 22L, value.dPad1)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).writeNative(addr + 24L, value.dName)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent> = TYPE_LAYOUT
    }
}

public open class Statfs(
    public var fVersion: UInt,
    public var fType: UInt,
    public var fFlags: ULong,
    public var fBsize: ULong,
    public var fIosize: ULong,
    public var fBlocks: ULong,
    public var fBfree: ULong,
    public var fBavail: Long,
    public var fFiles: ULong,
    public var fFfree: Long,
    public var fSyncwrites: ULong,
    public var fAsyncwrites: ULong,
    public var fSyncreads: ULong,
    public var fAsyncreads: ULong,
    public var fSpare: ULongArray,
    public var fNamemax: UInt,
    public var fOwner: UidT,
    public var fFsid: FsidT,
    public var fCharspare: MutableList<CChar>,
    public var fFstypename: MutableList<CChar>,
    public var fMntfromname: MutableList<CChar>,
    public var fMntonname: MutableList<CChar>,
) {
    public open fun clone(): Statfs = Statfs(fVersion, fType, fFlags, fBsize, fIosize, fBlocks, fBfree, fBavail, fFiles, fFfree, fSyncwrites, fAsyncwrites, fSyncreads, fAsyncreads, fSpare.copyOf(), fNamemax, fOwner, fFsid, fCharspare.toMutableList(), fFstypename.toMutableList(), fMntfromname.toMutableList(), fMntonname.toMutableList())

    override fun toString(): String = "statfs { f_version: $fVersion, f_type: $fType, f_flags: $fFlags, f_bsize: $fBsize, f_iosize: $fIosize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_syncwrites: $fSyncwrites, f_asyncwrites: $fAsyncwrites, f_syncreads: $fSyncreads, f_asyncreads: $fAsyncreads, f_spare: ${fSpare.asList()}, f_namemax: $fNamemax, f_owner: $fOwner, f_fsid: $fFsid, f_charspare: $fCharspare, f_fstypename: $fFstypename, f_mntfromname: $fMntfromname, f_mntonname: $fMntonname }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs",
                    fields =
                        listOf(
                            FieldSpec("fVersion", 4L, 4L),
                            FieldSpec("fType", 4L, 4L),
                            FieldSpec("fFlags", 8L, 8L),
                            FieldSpec("fBsize", 8L, 8L),
                            FieldSpec("fIosize", 8L, 8L),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fSyncwrites", 8L, 8L),
                            FieldSpec("fAsyncwrites", 8L, 8L),
                            FieldSpec("fSyncreads", 8L, 8L),
                            FieldSpec("fAsyncreads", 8L, 8L),
                            FieldSpec("fSpare", 80L, 8L),
                            FieldSpec("fNamemax", 4L, 4L),
                            FieldSpec("fOwner", 4L, 4L),
                            FieldSpec("fFsid", FsidT.typeLayout().sizeBytes, FsidT.typeLayout().alignBytes),
                            FieldSpec("fCharspare", 80L, 1L),
                            FieldSpec("fFstypename", 16L, 1L),
                            FieldSpec("fMntfromname", 1024L, 1L),
                            FieldSpec("fMntonname", 1024L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveArrayLayouts.uLongArray(10)).readNative(addr + 104L),
                        (PrimitiveLayouts.U32).readNative(addr + 184L),
                        (PrimitiveLayouts.U32).readNative(addr + 188L),
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 80)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fCharspare")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFstypename")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 1024)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fMntfromname")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 1024)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fMntonname")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.fVersion)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.fType)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.fFlags)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.fBsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.fIosize)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.fBfree)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.fBavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.fFiles)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.fFfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.fSyncwrites)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.fAsyncwrites)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.fSyncreads)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.fAsyncreads)
                    (PrimitiveArrayLayouts.uLongArray(10)).writeNative(addr + 104L, value.fSpare)
                    (PrimitiveLayouts.U32).writeNative(addr + 184L, value.fNamemax)
                    (PrimitiveLayouts.U32).writeNative(addr + 188L, value.fOwner)
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 80)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fCharspare"), value.fCharspare)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFstypename"), value.fFstypename)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 1024)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fMntfromname"), value.fMntfromname)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 1024)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fMntonname"), value.fMntonname)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statfs> = TYPE_LAYOUT
    }
}

public open class Vnstat internal constructor(
    public var vnFileid: ULong,
    public var vnSize: ULong,
    public var vnDev: ULong,
    public var vnFsid: ULong,
    vnMntdirCtorArg: MutPtr,
    public var vnType: CInt,
    public var vnMode: UShort,
    public var vnDevname: MutableList<CChar>,
) {
    public var vnMntdir: MutPtr = vnMntdirCtorArg
        internal set

    public open fun clone(): Vnstat = Vnstat(vnFileid, vnSize, vnDev, vnFsid, vnMntdir, vnType, vnMode, vnDevname.toMutableList())

    override fun toString(): String = "vnstat { vn_fileid: $vnFileid, vn_size: $vnSize, vn_dev: $vnDev, vn_fsid: $vnFsid, vn_mntdir: $vnMntdir, vn_type: $vnType, vn_mode: $vnMode, vn_devname: $vnDevname }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Vnstat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Vnstat",
                    fields =
                        listOf(
                            FieldSpec("vnFileid", 8L, 8L),
                            FieldSpec("vnSize", 8L, 8L),
                            FieldSpec("vnDev", 8L, 8L),
                            FieldSpec("vnFsid", 8L, 8L),
                            FieldSpec("vnMntdir", 8L, 8L),
                            FieldSpec("vnType", 4L, 4L),
                            FieldSpec("vnMode", 2L, 2L),
                            FieldSpec("vnDevname", ((SPECNAMELEN.toUsize() + 1u).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Vnstat(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 40L),
                        (PrimitiveLayouts.U16).readNative(addr + 44L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (SPECNAMELEN.toUsize() + 1u).toIndex())).readNative(addr + 46L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.vnFileid)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.vnSize)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.vnDev)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.vnFsid)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.vnMntdir)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 40L, value.vnType)
                    (PrimitiveLayouts.U16).writeNative(addr + 44L, value.vnMode)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (SPECNAMELEN.toUsize() + 1u).toIndex())).writeNative(addr + 46L, value.vnDevname)
                },
            )

        public fun typeLayout(): StructTypeLayout<Vnstat> = TYPE_LAYOUT

        public operator fun invoke(
            vnFileid: ULong,
            vnSize: ULong,
            vnDev: ULong,
            vnFsid: ULong,
            vnMntdir: MutPtr,
            vnType: CInt,
            vnMode: UShort,
            vnDevname: MutableList<CChar>,
        ): Vnstat =
            Vnstat(
                vnFileid = vnFileid,
                vnSize = vnSize,
                vnDev = vnDev,
                vnFsid = vnFsid,
                vnMntdirCtorArg = vnMntdir,
                vnType = vnType,
                vnMode = vnMode,
                vnDevname = vnDevname,
            )
    }
}
