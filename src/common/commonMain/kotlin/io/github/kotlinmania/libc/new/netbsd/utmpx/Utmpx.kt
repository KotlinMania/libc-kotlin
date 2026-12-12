// port-lint: source new/netbsd/utmpx_.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.netbsd.utmpx

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.qurt.PidT
import io.github.kotlinmania.libc.new.qurt.Timeval
import io.github.kotlinmania.libc.new.qurt.UidT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.SockaddrStorage
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// Header: `utmpx.h`
//
// <https://github.com/NetBSD/src/blob/master/include/utmp.h>

// pub const _PATH_UTMPX: &[cChar; 14] = b"/var/run/utmpx";
// pub const _PATH_WTMPX: &[cChar; 14] = b"/var/log/wtmpx";
// pub const _PATH_LASTLOGX: &[cChar; 17] = b"/var/log/lastlogx";
// pub const _PATH_UTMP_UPDATE: &[cChar; 24] = b"/usr/libexec/utmpUpdate";
public val UTX_USERSIZE: Int = 32

public val UTX_LINESIZE: Int = 32

public val UTX_IDSIZE: Int = 4

public val UTX_HOSTSIZE: Int = 256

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
public val UTX_PADSIZE: Int =
    if (true) {
        36
    } else {
        40
    }

public open class Utmpx(
    public var utName: UByteArray,
    public var utId: UByteArray,
    public var utLine: UByteArray,
    public var utHost: UByteArray,
    public var utSession: UShort,
    public var utType: UShort,
    public var utPid: PidT,
    public var utExit: ExitStatus,
    // Note(netbsd): when anonymous struct are supported
    public var utSs: SockaddrStorage,
    public var utTv: Timeval,
    public var utPad: UByteArray,
) {
    public open fun clone(): Utmpx = Utmpx(utName, utId, utLine, utHost, utSession, utType, utPid, utExit, utSs, utTv, utPad)

    override fun toString(): String = "Utmpx(utName=$utName, utId=$utId, utLine=$utLine, utHost=$utHost, utSession=$utSession, utType=$utType, utPid=$utPid, utExit=$utExit, utSs=$utSs, utTv=$utTv, utPad=$utPad)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utmpx> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utmpx",
                    fields =
                        listOf(
                            FieldSpec("utName", ((UTX_USERSIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("utId", ((UTX_IDSIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("utLine", ((UTX_LINESIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("utHost", ((UTX_HOSTSIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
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
                        (PrimitiveArrayLayouts.uByteArray(UTX_USERSIZE)).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(UTX_IDSIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utId")),
                        (PrimitiveArrayLayouts.uByteArray(UTX_LINESIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utLine")),
                        (PrimitiveArrayLayouts.uByteArray(UTX_HOSTSIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSession")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utType")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPid")),
                        (ExitStatus.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utExit")),
                        (SockaddrStorage.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSs")),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv")),
                        (PrimitiveArrayLayouts.uByteArray(UTX_PADSIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPad")),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(UTX_USERSIZE)).writeNative(addr, value.utName)
                    (PrimitiveArrayLayouts.uByteArray(UTX_IDSIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utId"), value.utId)
                    (PrimitiveArrayLayouts.uByteArray(UTX_LINESIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utLine"), value.utLine)
                    (PrimitiveArrayLayouts.uByteArray(UTX_HOSTSIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost"), value.utHost)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSession"), value.utSession)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utType"), value.utType)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPid"), value.utPid)
                    (ExitStatus.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utExit"), value.utExit)
                    (SockaddrStorage.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSs"), value.utSs)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv"), value.utTv)
                    (PrimitiveArrayLayouts.uByteArray(UTX_PADSIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPad"), value.utPad)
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
    public var llLine: UByteArray,
    public var llHost: UByteArray,
    public var llSs: SockaddrStorage,
) {
    public open fun clone(): Lastlogx = Lastlogx(llTv, llLine, llHost, llSs)

    override fun toString(): String = "Lastlogx(llTv=$llTv, llLine=$llLine, llHost=$llHost, llSs=$llSs)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Lastlogx> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Lastlogx",
                    fields =
                        listOf(
                            FieldSpec("llTv", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("llLine", ((UTX_LINESIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("llHost", ((UTX_HOSTSIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("llSs", SockaddrStorage.typeLayout().sizeBytes, SockaddrStorage.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Lastlogx(
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llTv")),
                        (PrimitiveArrayLayouts.uByteArray(UTX_LINESIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llLine")),
                        (PrimitiveArrayLayouts.uByteArray(UTX_HOSTSIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llHost")),
                        (SockaddrStorage.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llSs")),
                    )
                },
                { addr, value ->
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llTv"), value.llTv)
                    (PrimitiveArrayLayouts.uByteArray(UTX_LINESIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llLine"), value.llLine)
                    (PrimitiveArrayLayouts.uByteArray(UTX_HOSTSIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llHost"), value.llHost)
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
