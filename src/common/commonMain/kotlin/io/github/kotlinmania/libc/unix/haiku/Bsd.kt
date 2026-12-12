// port-lint: source unix/haiku/bsd.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.haiku

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UintptrT
import io.github.kotlinmania.libc.unix.haiku.b64.ElfAddr
import io.github.kotlinmania.libc.unix.haiku.b64.ElfHalf
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// This file contains the BSD APIs available in Haiku. It corresponds to the
// header files in `headers / compatibility / bsd`.
//
// Note that Haiku's BSD compatibility is a combination of system APIs and
// utility libraries. There should only be system APIs in `libc`. When you are
// trying to determine whether something should be included in this file, the
// best indicator is whether it also exists in the BSD-specific definitions in
// this libc crate.

// stringlist.h (utility library)
// Note: this is kept because it was previously introduced
public typealias StringList = Stringlist

// stringlist.h (utility library)
// Note: this is kept because it was previously introduced
public open class Stringlist internal constructor(
    slStrCtorArg: MutPtr,
    public var slMax: SizeT,
    public var slCur: SizeT,
) {
    public var slStr: MutPtr = slStrCtorArg
        internal set

    public open fun clone(): Stringlist = Stringlist(slStr, slMax, slCur)

    override fun toString(): String = "Stringlist(slStr=$slStr, slMax=$slMax, slCur=$slCur)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stringlist> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stringlist",
                    fields =
                        listOf(
                            FieldSpec("slStr", 8L, 8L),
                            FieldSpec("slMax", 8L, 8L),
                            FieldSpec("slCur", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stringlist(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.slStr)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.slMax)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.slCur)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stringlist> = TYPE_LAYOUT

        public operator fun invoke(
            slStr: MutPtr,
            slMax: SizeT,
            slCur: SizeT,
        ): Stringlist =
            Stringlist(
                slStrCtorArg = slStr,
                slMax = slMax,
                slCur = slCur,
            )
    }
}

// sys/event.h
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

    public open fun clone(): Kevent = Kevent(ident, filter, flags, fflags, data, udata, ext)

    override fun toString(): String = "Kevent(ident=$ident, filter=$filter, flags=$flags, fflags=$fflags, data=$data, udata=$udata, ext=$ext)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Kevent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Kevent",
                    fields =
                        listOf(
                            FieldSpec("ident", 8L, 8L),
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
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 8L),
                        (PrimitiveLayouts.U16).readNative(addr + 10L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveArrayLayouts.uLongArray(4)).readNative(addr + 32L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.ident)
                    (PrimitiveLayouts.I16).writeNative(addr + 8L, value.filter)
                    (PrimitiveLayouts.U16).writeNative(addr + 10L, value.flags)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.fflags)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.data)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.udata)
                    (PrimitiveArrayLayouts.uLongArray(4)).writeNative(addr + 32L, value.ext)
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

// sys/linkElf.h
public open class DlPhdrInfo internal constructor(
    public var dlpiAddr: ElfAddr,
    dlpiNameCtorArg: ConstPtr,
    dlpiPhdrCtorArg: ConstPtr,
    public var dlpiPhnum: ElfHalf,
) {
    public var dlpiName: ConstPtr = dlpiNameCtorArg
        internal set

    public var dlpiPhdr: ConstPtr = dlpiPhdrCtorArg
        internal set

    public open fun clone(): DlPhdrInfo = DlPhdrInfo(dlpiAddr, dlpiName, dlpiPhdr, dlpiPhnum)

    override fun toString(): String = "DlPhdrInfo(dlpiAddr=$dlpiAddr, dlpiName=$dlpiName, dlpiPhdr=$dlpiPhdr, dlpiPhnum=$dlpiPhnum)"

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
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DlPhdrInfo(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dlpiAddr)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 8L, value.dlpiName)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 16L, value.dlpiPhdr)
                    (PrimitiveLayouts.U16).writeNative(addr + 24L, value.dlpiPhnum)
                },
            )

        public fun typeLayout(): StructTypeLayout<DlPhdrInfo> = TYPE_LAYOUT

        public operator fun invoke(
            dlpiAddr: ElfAddr,
            dlpiName: ConstPtr,
            dlpiPhdr: ConstPtr,
            dlpiPhnum: ElfHalf,
        ): DlPhdrInfo =
            DlPhdrInfo(
                dlpiAddr = dlpiAddr,
                dlpiNameCtorArg = dlpiName,
                dlpiPhdrCtorArg = dlpiPhdr,
                dlpiPhnum = dlpiPhnum,
            )
    }
}

// sys/event.h
public val EVFILT_READ: Short = (-1).toShort()

public val EVFILT_WRITE: Short = (-2).toShort()

public val EVFILT_PROC: Short = (-5).toShort()

public val EV_ADD: UShort = 0x0001u.toUShort()

public val EV_DELETE: UShort = 0x0002u.toUShort()

public val EV_ONESHOT: UShort = 0x0010u.toUShort()

public val EV_CLEAR: UShort = 0x0020u.toUShort()

public val EV_EOF: UShort = 0x8000u.toUShort()

public val EV_ERROR: UShort = 0x4000u.toUShort()

public val NOTE_EXIT: UInt = 0x80000000u

// sys/ioccom.h
public val IOC_VOID: CUlong = 0x20000000uL

public val IOC_OUT: CUlong = 0x40000000uL

public val IOC_IN: CUlong = 0x80000000uL

public val IOC_INOUT: CUlong = IOC_IN or IOC_OUT

public val IOC_DIRMASK: CUlong = 0xe0000000uL

// stdlib.h
public expect fun daemon(nochdir: CInt, noclose: CInt): CInt

public expect fun getprogname(): ConstPtr

public expect fun setprogname(progname: ConstPtr)

public expect fun arc4random(): UInt

public expect fun arc4randomUniform(upperBound: UInt): UInt

public expect fun arc4randomBuf(buf: MutPtr, n: SizeT)

public expect fun mkstemps(template: MutPtr, suffixlen: CInt): CInt

public expect fun strtonum(nptr: ConstPtr, minval: CLonglong, maxval: CLonglong, errstr: MutPtr): CLonglong

// pty.h
public expect fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt

public expect fun loginTty(fd: CInt): CInt

public expect fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT

// string.h
public expect fun strsep(string: MutPtr, delimiters: ConstPtr): MutPtr

public expect fun explicitBzero(buf: MutPtr, len: SizeT)

// stringlist.h (utility library)
// Note: this is kept because it was previously introduced
public expect fun slInit(): MutPtr

public expect fun slAdd(sl: MutPtr, n: MutPtr): CInt

public expect fun slFree(sl: MutPtr, i: CInt)

public expect fun slFind(sl: MutPtr, n: MutPtr): MutPtr

// sys/event.h
public expect fun kqueue(): CInt

public expect fun kevent(kq: CInt, changelist: ConstPtr, nchanges: CInt, eventlist: MutPtr, nevents: CInt, timeout: ConstPtr): CInt

// sys/linkElf.h
public expect fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt

// sys/time.h
public expect fun lutimes(file: ConstPtr, times: ConstPtr): CInt

// sys/uov.h
public expect fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT

public expect fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT

// sys/wait.h
public expect fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT
