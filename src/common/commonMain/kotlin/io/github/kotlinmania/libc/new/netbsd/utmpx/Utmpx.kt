// port-lint: source new/netbsd/utmpx_.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.netbsd.utmpx

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.qurt.PidT
import io.github.kotlinmania.libc.new.qurt.Timeval
import io.github.kotlinmania.libc.new.qurt.UidT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.SockaddrStorage
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

// Header: `utmpx.h`
//
// <https://github.com/NetBSD/src/blob/master/include/utmp.h>

// pub const _PATH_UTMPX: &[cChar; 14] = b"/var/run/utmpx";
// pub const _PATH_WTMPX: &[cChar; 14] = b"/var/log/wtmpx";
// pub const _PATH_LASTLOGX: &[cChar; 17] = b"/var/log/lastlogx";
// pub const _PATH_UTMP_UPDATE: &[cChar; 24] = b"/usr/libexec/utmpUpdate";
public val UTX_USERSIZE: Usize = 32u.toUsize()

public val UTX_LINESIZE: Usize = 32u.toUsize()

public val UTX_IDSIZE: Usize = 4u.toUsize()

public val UTX_HOSTSIZE: Usize = 256u.toUsize()

public val EMPTY: UShort = 0u.toUShort()

public val RUN_LVL: UShort = 1u.toUShort()

public val BOOT_TIME: UShort = 2u.toUShort()

public val OLD_TIME: UShort = 3u.toUShort()

public val NEW_TIME: UShort = 4u.toUShort()

public val INIT_PROCESS: UShort = 5u.toUShort()

public val LOGIN_PROCESS: UShort = 6u.toUShort()

public val USER_PROCESS: UShort = 7u.toUShort()

public val DEAD_PROCESS: UShort = 8u.toUShort()

public val ACCOUNTING: UShort = 9u.toUShort()

public val SIGNATURE: UShort = 10u.toUShort()

public val DOWN_TIME: UShort = 11u.toUShort()

// Expression based on the comment in NetBSD source.
public val UTX_PADSIZE: Usize =
    if (true) {
        36u.toUsize()
    } else {
        40u.toUsize()
    }

public open class Utmpx(
    public var utName: MutableList<CChar>,
    public var utId: MutableList<CChar>,
    public var utLine: MutableList<CChar>,
    public var utHost: MutableList<CChar>,
    public var utSession: UShort,
    public var utType: UShort,
    public var utPid: PidT,
    public var utExit: ExitStatus,
    // Note(netbsd): when anonymous struct are supported
    public var utSs: SockaddrStorage,
    public var utTv: Timeval,
    public var utPad: UByteArray,
) {
    public open fun clone(): Utmpx = Utmpx(utName.toMutableList(), utId.toMutableList(), utLine.toMutableList(), utHost.toMutableList(), utSession, utType, utPid, utExit, utSs.clone(), utTv.clone(), utPad.copyOf())

    override fun toString(): String = "utmpx { ut_name: $utName, ut_id: $utId, ut_line: $utLine, ut_host: $utHost, ut_session: $utSession, ut_type: $utType, ut_pid: $utPid, ut_exit: $utExit, ut_ss: $utSs, ut_tv: $utTv, ut_pad: ${utPad.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utmpx> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utmpx",
                    fields =
                        listOf(
                            FieldSpec("utName", ((UTX_USERSIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("utId", ((UTX_IDSIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("utLine", ((UTX_LINESIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("utHost", ((UTX_HOSTSIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("utSession", 2L, 2L),
                            FieldSpec("utType", 2L, 2L),
                            FieldSpec("utPid", 4L, 4L),
                            FieldSpec("utExit", 4L, 2L),
                            FieldSpec("utSs", SockaddrStorage.typeLayout().sizeBytes, SockaddrStorage.typeLayout().alignBytes),
                            FieldSpec("utTv", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("utPad", ((UTX_PADSIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utmpx(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_USERSIZE.toIndex())).readNative(addr).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_IDSIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utId")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_LINESIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utLine")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_HOSTSIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost")).toMutableList(),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSession")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utType")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPid")),
                        (ExitStatus.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utExit")),
                        (SockaddrStorage.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSs")),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv")),
                        (PrimitiveArrayLayouts.uByteArray(UTX_PADSIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPad")),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_USERSIZE.toIndex())).writeNative(addr, value.utName)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_IDSIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utId"), value.utId)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_LINESIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utLine"), value.utLine)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_HOSTSIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost"), value.utHost)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSession"), value.utSession)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utType"), value.utType)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPid"), value.utPid)
                    (ExitStatus.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utExit"), value.utExit)
                    (SockaddrStorage.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSs"), value.utSs)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv"), value.utTv)
                    (PrimitiveArrayLayouts.uByteArray(UTX_PADSIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPad"), value.utPad)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utmpx> = TYPE_LAYOUT
    }
}

public open class ExitStatus(
    public var eTermination: UShort,
    public var eExit: UShort,
) {
    public open fun clone(): ExitStatus = ExitStatus(eTermination, eExit)

    override fun toString(): String = "__exit_status { e_termination: $eTermination, e_exit: $eExit }"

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
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.eTermination)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.eExit)
                },
            )

        public fun typeLayout(): StructTypeLayout<ExitStatus> = TYPE_LAYOUT
    }
}

public open class Lastlogx(
    public var llTv: Timeval,
    public var llLine: MutableList<CChar>,
    public var llHost: MutableList<CChar>,
    public var llSs: SockaddrStorage,
) {
    public open fun clone(): Lastlogx = Lastlogx(llTv.clone(), llLine.toMutableList(), llHost.toMutableList(), llSs.clone())

    override fun toString(): String = "lastlogx { ll_tv: $llTv, ll_line: $llLine, ll_host: $llHost, ll_ss: $llSs }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Lastlogx> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Lastlogx",
                    fields =
                        listOf(
                            FieldSpec("llTv", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("llLine", ((UTX_LINESIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("llHost", ((UTX_HOSTSIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("llSs", SockaddrStorage.typeLayout().sizeBytes, SockaddrStorage.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Lastlogx(
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llTv")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_LINESIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llLine")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_HOSTSIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llHost")).toMutableList(),
                        (SockaddrStorage.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llSs")),
                    )
                },
                { addr, value ->
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llTv"), value.llTv)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_LINESIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llLine"), value.llLine)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_HOSTSIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llHost"), value.llHost)
                    (SockaddrStorage.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llSs"), value.llSs)
                },
            )

        public fun typeLayout(): StructTypeLayout<Lastlogx> = TYPE_LAYOUT
    }
}

public expect fun setutxent()

public expect fun endutxent()

public expect fun getutxent(): MutPtr

public expect fun getutxid(ut: ConstPtr): MutPtr

public expect fun getutxline(ut: ConstPtr): MutPtr

public expect fun pututxline(ut: ConstPtr): MutPtr

public expect fun updwtmpx(file: ConstPtr, ut: ConstPtr): CInt

public expect fun getlastlogx(fname: ConstPtr, uid: UidT, ll: MutPtr): MutPtr

public expect fun updlastlogx(fname: ConstPtr, uid: UidT, ll: MutPtr): CInt

public expect fun getutmp(ux: ConstPtr, u: MutPtr)

public expect fun getutmpx(u: ConstPtr, ux: MutPtr)

public expect fun utmpxname(file: ConstPtr): CInt
