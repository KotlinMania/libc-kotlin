@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.android.b64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.SighandlerT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.android.FsidT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public fun interface FnCallback {
    public operator fun invoke()
}

public open class SigsetT(
    public var value: MutableList<CUlong>,
) {
    public open fun clone(): SigsetT = SigsetT(value.toMutableList())

    override fun toString(): String = "sigset_t { __val: $value }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SigsetT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SigsetT",
                    fields =
                        listOf(
                            FieldSpec("value", ((1).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SigsetT(
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 1)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 1)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value"), value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<SigsetT> = TYPE_LAYOUT
    }
}

public open class Sigaction(
    public var saFlags: CInt,
    public var saSigaction: SighandlerT,
    public var saMask: SigsetT,
    public var saRestorer: CFnPtr?,
) {
    public open fun clone(): Sigaction = Sigaction(saFlags, saSigaction, saMask.clone(), saRestorer)

    override fun toString(): String = "sigaction { sa_flags: $saFlags, sa_sigaction: $saSigaction, sa_mask: $saMask, sa_restorer: ${saRestorer?.let { "Some($it)" } ?: "None"} }"

    public companion object
}

public open class Rlimit64(
    public var rlimCur: CUlonglong,
    public var rlimMax: CUlonglong,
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
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr, value.rlimCur)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 8L, value.rlimMax)
                },
            )

        public fun typeLayout(): StructTypeLayout<Rlimit64> = TYPE_LAYOUT
    }
}

public open class PthreadAttrT internal constructor(
    public var flags: UInt,
    stackBaseCtorArg: MutPtr,
    public var stackSize: SizeT,
    public var guardSize: SizeT,
    public var schedPolicy: Int,
    public var schedPriority: Int,
    public var reserved: MutableList<CChar>,
) {
    public var stackBase: MutPtr = stackBaseCtorArg
        internal set

    public open fun clone(): PthreadAttrT = PthreadAttrT(flags, stackBase, stackSize, guardSize, schedPolicy, schedPriority, reserved.toMutableList())

    override fun toString(): String = "pthread_attr_t { flags: $flags, stack_base: $stackBase, stack_size: $stackSize, guard_size: $guardSize, sched_policy: $schedPolicy, sched_priority: $schedPriority, __reserved: $reserved }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadAttrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadAttrT",
                    fields =
                        listOf(
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("stackBase", 8L, 8L),
                            FieldSpec("stackSize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("guardSize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("schedPolicy", 4L, 4L),
                            FieldSpec("schedPriority", 4L, 4L),
                            FieldSpec("reserved", 16L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadAttrT(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stackSize")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("guardSize")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("schedPolicy")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("schedPriority")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.flags)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.stackBase)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stackSize"), value.stackSize)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("guardSize"), value.guardSize)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("schedPolicy"), value.schedPolicy)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("schedPriority"), value.schedPriority)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadAttrT> = TYPE_LAYOUT

        public operator fun invoke(
            flags: UInt,
            stackBase: MutPtr,
            stackSize: SizeT,
            guardSize: SizeT,
            schedPolicy: Int,
            schedPriority: Int,
            reserved: MutableList<CChar>,
        ): PthreadAttrT =
            PthreadAttrT(
                flags = flags,
                stackBaseCtorArg = stackBase,
                stackSize = stackSize,
                guardSize = guardSize,
                schedPolicy = schedPolicy,
                schedPriority = schedPriority,
                reserved = reserved,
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

public open class Statfs(
    public var fType: ULong,
    public var fBsize: ULong,
    public var fBlocks: ULong,
    public var fBfree: ULong,
    public var fBavail: ULong,
    public var fFiles: ULong,
    public var fFfree: ULong,
    public var fFsid: FsidT,
    public var fNamelen: ULong,
    public var fFrsize: ULong,
    public var fFlags: ULong,
    public var fSpare: ULongArray,
) {
    public open fun clone(): Statfs = Statfs(fType, fBsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid.clone(), fNamelen, fFrsize, fFlags, fSpare.copyOf())

    override fun toString(): String = "statfs { f_type: $fType, f_bsize: $fBsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_fsid: $fFsid, f_namelen: $fNamelen, f_frsize: $fFrsize, f_flags: $fFlags, f_spare: ${fSpare.asList()} }"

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
                            FieldSpec("fFsid", FsidT.typeLayout().sizeBytes, FsidT.typeLayout().alignBytes),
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
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags")),
                        (PrimitiveArrayLayouts.uLongArray(4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.fType)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.fBsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.fBavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.fFiles)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.fFfree)
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen"), value.fNamelen)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags"), value.fFlags)
                    (PrimitiveArrayLayouts.uLongArray(4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statfs> = TYPE_LAYOUT
    }
}

public open class Sysinfo(
    public var uptime: CLong,
    public var loads: MutableList<CUlong>,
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
    public var f: MutableList<CChar>,
) {
    public open fun clone(): Sysinfo = Sysinfo(uptime, loads.toMutableList(), totalram, freeram, sharedram, bufferram, totalswap, freeswap, procs, pad, totalhigh, freehigh, memUnit, f.toMutableList())

    override fun toString(): String = "sysinfo { uptime: $uptime, loads: $loads, totalram: $totalram, freeram: $freeram, sharedram: $sharedram, bufferram: $bufferram, totalswap: $totalswap, freeswap: $freeswap, procs: $procs, pad: $pad, totalhigh: $totalhigh, freehigh: $freehigh, mem_unit: $memUnit, _f: $f }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sysinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sysinfo",
                    fields =
                        listOf(
                            FieldSpec("uptime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("loads", ((3).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("totalram", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("freeram", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("sharedram", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("bufferram", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("totalswap", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("freeswap", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("procs", 2L, 2L),
                            FieldSpec("pad", 2L, 2L),
                            FieldSpec("totalhigh", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("freehigh", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("memUnit", 4L, 4L),
                            FieldSpec("f", 0L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sysinfo(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uptime")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 3)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("loads")).toMutableList(),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("totalram")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freeram")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sharedram")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bufferram")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("totalswap")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freeswap")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("procs")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("totalhigh")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freehigh")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("memUnit")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 0)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("f")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uptime"), value.uptime)
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 3)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("loads"), value.loads)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("totalram"), value.totalram)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freeram"), value.freeram)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sharedram"), value.sharedram)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bufferram"), value.bufferram)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("totalswap"), value.totalswap)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freeswap"), value.freeswap)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("procs"), value.procs)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad"), value.pad)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("totalhigh"), value.totalhigh)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freehigh"), value.freehigh)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("memUnit"), value.memUnit)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 0)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("f"), value.f)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sysinfo> = TYPE_LAYOUT
    }
}

public open class Statfs64(
    public var fType: ULong,
    public var fBsize: ULong,
    public var fBlocks: ULong,
    public var fBfree: ULong,
    public var fBavail: ULong,
    public var fFiles: ULong,
    public var fFfree: ULong,
    public var fFsid: FsidT,
    public var fNamelen: ULong,
    public var fFrsize: ULong,
    public var fFlags: ULong,
    public var fSpare: ULongArray,
) {
    public open fun clone(): Statfs64 = Statfs64(fType, fBsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid.clone(), fNamelen, fFrsize, fFlags, fSpare.copyOf())

    override fun toString(): String = "statfs64 { f_type: $fType, f_bsize: $fBsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_fsid: $fFsid, f_namelen: $fNamelen, f_frsize: $fFrsize, f_flags: $fFlags, f_spare: ${fSpare.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs64",
                    fields =
                        listOf(
                            FieldSpec("fType", 8L, 8L),
                            FieldSpec("fBsize", 8L, 8L),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFsid", FsidT.typeLayout().sizeBytes, FsidT.typeLayout().alignBytes),
                            FieldSpec("fNamelen", 8L, 8L),
                            FieldSpec("fFrsize", 8L, 8L),
                            FieldSpec("fFlags", 8L, 8L),
                            FieldSpec("fSpare", 32L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs64(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags")),
                        (PrimitiveArrayLayouts.uLongArray(4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.fType)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.fBsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.fBavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.fFiles)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.fFfree)
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen"), value.fNamelen)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags"), value.fFlags)
                    (PrimitiveArrayLayouts.uLongArray(4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statfs64> = TYPE_LAYOUT
    }
}

public open class Statvfs64(
    public var fBsize: CUlong,
    public var fFrsize: CUlong,
    public var fBlocks: ULong,
    public var fBfree: ULong,
    public var fBavail: ULong,
    public var fFiles: ULong,
    public var fFfree: ULong,
    public var fFavail: ULong,
    public var fFsid: CUlong,
    public var fFlag: CUlong,
    public var fNamemax: CUlong,
    public var fSpare: MutableList<CInt>,
) {
    public open fun clone(): Statvfs64 = Statvfs64(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fFlag, fNamemax, fSpare.toMutableList())

    override fun toString(): String = "statvfs64 { f_bsize: $fBsize, f_frsize: $fFrsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_favail: $fFavail, f_fsid: $fFsid, f_flag: $fFlag, f_namemax: $fNamemax, __f_spare: $fSpare }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statvfs64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statvfs64",
                    fields =
                        listOf(
                            FieldSpec("fBsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFrsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFavail", 8L, 8L),
                            FieldSpec("fFsid", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFlag", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fNamemax", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fSpare", 24L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statvfs64(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 6)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks"), value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree"), value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail"), value.fBavail)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail"), value.fFavail)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag"), value.fFlag)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax"), value.fNamemax)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 6)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs64> = TYPE_LAYOUT
    }
}

public open class PthreadBarrierT(
    public var private: LongArray,
) {
    public open fun clone(): PthreadBarrierT = PthreadBarrierT(private.copyOf())

    override fun toString(): String = "pthread_barrier_t { __private: ${private.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadBarrierT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadBarrierT",
                    fields =
                        listOf(
                            FieldSpec("private", 32L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadBarrierT(
                        (PrimitiveArrayLayouts.longArray(4)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.longArray(4)).writeNative(addr, value.private)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadBarrierT> = TYPE_LAYOUT
    }
}

public open class PthreadSpinlockT(
    public var private: Long,
) {
    public open fun clone(): PthreadSpinlockT = PthreadSpinlockT(private)

    override fun toString(): String = "pthread_spinlock_t { __private: $private }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadSpinlockT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadSpinlockT",
                    fields =
                        listOf(
                            FieldSpec("private", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadSpinlockT(
                        (PrimitiveLayouts.I64).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.private)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadSpinlockT> = TYPE_LAYOUT
    }
}

public open class PthreadMutexT(
    public var value: CInt,
    public var reserved: MutableList<CChar>,
) {
    public open fun clone(): PthreadMutexT = PthreadMutexT(value, reserved.toMutableList())

    override fun toString(): String = "pthread_mutex_t { value: $value, __reserved: $reserved }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexT",
                    fields =
                        listOf(
                            FieldSpec("value", 4L, 4L),
                            FieldSpec("reserved", 36L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 36)).readNative(addr + 4L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.value)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 36)).writeNative(addr + 4L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexT> = TYPE_LAYOUT
    }
}

public open class PthreadCondT(
    public var value: CInt,
    public var reserved: MutableList<CChar>,
) {
    public open fun clone(): PthreadCondT = PthreadCondT(value, reserved.toMutableList())

    override fun toString(): String = "pthread_cond_t { value: $value, __reserved: $reserved }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadCondT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadCondT",
                    fields =
                        listOf(
                            FieldSpec("value", 4L, 4L),
                            FieldSpec("reserved", 44L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 44)).readNative(addr + 4L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.value)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 44)).writeNative(addr + 4L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadCondT> = TYPE_LAYOUT
    }
}

public open class PthreadRwlockT(
    public var numLocks: CInt,
    public var writerThreadId: CInt,
    public var pendingReaders: CInt,
    public var pendingWriters: CInt,
    public var attr: Int,
    public var reserved: MutableList<CChar>,
) {
    public open fun clone(): PthreadRwlockT = PthreadRwlockT(numLocks, writerThreadId, pendingReaders, pendingWriters, attr, reserved.toMutableList())

    override fun toString(): String = "pthread_rwlock_t { numLocks: $numLocks, writerThreadId: $writerThreadId, pendingReaders: $pendingReaders, pendingWriters: $pendingWriters, attr: $attr, __reserved: $reserved }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockT",
                    fields =
                        listOf(
                            FieldSpec("numLocks", 4L, 4L),
                            FieldSpec("writerThreadId", 4L, 4L),
                            FieldSpec("pendingReaders", 4L, 4L),
                            FieldSpec("pendingWriters", 4L, 4L),
                            FieldSpec("attr", 4L, 4L),
                            FieldSpec("reserved", 36L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 36)).readNative(addr + 20L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.numLocks)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.writerThreadId)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.pendingReaders)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.pendingWriters)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.attr)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 36)).writeNative(addr + 20L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockT> = TYPE_LAYOUT
    }
}

public open class Sigset64T(
    public var bits: MutableList<CUlong>,
) {
    public open fun clone(): Sigset64T = Sigset64T(bits.toMutableList())

    override fun toString(): String = "sigset64_t { __bits: $bits }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sigset64T> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sigset64T",
                    fields =
                        listOf(
                            FieldSpec("bits", ((1).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigset64T(
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 1)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bits")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 1)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bits"), value.bits)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sigset64T> = TYPE_LAYOUT
    }
}
