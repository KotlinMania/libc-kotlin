@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.IFNAMSIZ
import io.github.kotlinmania.libc.unix.In6Addr
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.Timeval
import io.github.kotlinmania.libc.unix.linuxlike.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.SIZEOF_PTHREAD_COND_T
import io.github.kotlinmania.libc.unix.linuxlike.SaFamilyT
import io.github.kotlinmania.libc.unix.linuxlike.SchedParam
import io.github.kotlinmania.libc.unix.linuxlike.Sockaddr
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.SIZEOF_PTHREAD_RWLOCKATTR_T
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.SigsetT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.S64
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.U64
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.x8664.SIZEOF_PTHREAD_BARRIERATTR_T
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.x8664.SIZEOF_PTHREAD_CONDATTR_T
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.x8664.SIZEOF_PTHREAD_MUTEXATTR_T
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.x8664.notx32.SIZEOF_PTHREAD_BARRIER_T
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.x8664.notx32.SIZEOF_PTHREAD_MUTEX_T
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.x8664.notx32.SIZEOF_PTHREAD_RWLOCK_T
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
import io.github.kotlinmania.rustlang.core.mem.asPtr
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.mem.linearSliceView
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result

// linux/cnProc.h
// These functions are not available on OpenHarmony
// LFS64 extensions
//
// * musl has 64-bit versions only so aliases the LFS64 symbols to the standard ones
public open class Dqblk(
    public var dqbBhardlimit: ULong,
    public var dqbBsoftlimit: ULong,
    public var dqbCurspace: ULong,
    public var dqbIhardlimit: ULong,
    public var dqbIsoftlimit: ULong,
    public var dqbCurinodes: ULong,
    public var dqbBtime: ULong,
    public var dqbItime: ULong,
    public var dqbValid: UInt,
) {
    public open fun clone(): Dqblk = Dqblk(dqbBhardlimit, dqbBsoftlimit, dqbCurspace, dqbIhardlimit, dqbIsoftlimit, dqbCurinodes, dqbBtime, dqbItime, dqbValid)

    override fun toString(): String = "Dqblk(dqbBhardlimit=$dqbBhardlimit, dqbBsoftlimit=$dqbBsoftlimit, dqbCurspace=$dqbCurspace, dqbIhardlimit=$dqbIhardlimit, dqbIsoftlimit=$dqbIsoftlimit, dqbCurinodes=$dqbCurinodes, dqbBtime=$dqbBtime, dqbItime=$dqbItime, dqbValid=$dqbValid)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dqblk> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dqblk",
                    fields =
                        listOf(
                            FieldSpec("dqbBhardlimit", 8L, 8L),
                            FieldSpec("dqbBsoftlimit", 8L, 8L),
                            FieldSpec("dqbCurspace", 8L, 8L),
                            FieldSpec("dqbIhardlimit", 8L, 8L),
                            FieldSpec("dqbIsoftlimit", 8L, 8L),
                            FieldSpec("dqbCurinodes", 8L, 8L),
                            FieldSpec("dqbBtime", 8L, 8L),
                            FieldSpec("dqbItime", 8L, 8L),
                            FieldSpec("dqbValid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dqblk(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.U32).readNative(addr + 64L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dqbBhardlimit)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.dqbBsoftlimit)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.dqbCurspace)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.dqbIhardlimit)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.dqbIsoftlimit)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.dqbCurinodes)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.dqbBtime)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.dqbItime)
                    (PrimitiveLayouts.U32).writeNative(addr + 64L, value.dqbValid)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dqblk> = TYPE_LAYOUT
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

public open class FanoutArgs(
    public var id: U16,
    public var typeFlags: U16,
    public var maxNumMembers: U32,
) {
    public open fun clone(): FanoutArgs = FanoutArgs(id, typeFlags, maxNumMembers)

    override fun toString(): String = "FanoutArgs(id=$id, typeFlags=$typeFlags, maxNumMembers=$maxNumMembers)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FanoutArgs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FanoutArgs",
                    fields =
                        listOf(
                            FieldSpec("id", 2L, 2L),
                            FieldSpec("typeFlags", 2L, 2L),
                            FieldSpec("maxNumMembers", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FanoutArgs(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.id)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.typeFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.maxNumMembers)
                },
            )

        public fun typeLayout(): StructTypeLayout<FanoutArgs> = TYPE_LAYOUT
    }
}

public open class SockaddrPkt(
    public var spktFamily: CUshort,
    public var spktDevice: UByteArray,
    public var spktProtocol: CUshort,
) {
    public open fun clone(): SockaddrPkt = SockaddrPkt(spktFamily, spktDevice, spktProtocol)

    override fun toString(): String = "SockaddrPkt(spktFamily=$spktFamily, spktDevice=$spktDevice, spktProtocol=$spktProtocol)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrPkt> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrPkt",
                    fields =
                        listOf(
                            FieldSpec("spktFamily", 2L, 2L),
                            FieldSpec("spktDevice", 14L, 1L),
                            FieldSpec("spktProtocol", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrPkt(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(14)).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.spktFamily)
                    (PrimitiveArrayLayouts.uByteArray(14)).writeNative(addr + 2L, value.spktDevice)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.spktProtocol)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrPkt> = TYPE_LAYOUT
    }
}

public open class TpacketAuxdata(
    public var tpStatus: U32,
    public var tpLen: U32,
    public var tpSnaplen: U32,
    public var tpMac: U16,
    public var tpNet: U16,
    public var tpVlanTci: U16,
    public var tpVlanTpid: U16,
) {
    public open fun clone(): TpacketAuxdata = TpacketAuxdata(tpStatus, tpLen, tpSnaplen, tpMac, tpNet, tpVlanTci, tpVlanTpid)

    override fun toString(): String = "TpacketAuxdata(tpStatus=$tpStatus, tpLen=$tpLen, tpSnaplen=$tpSnaplen, tpMac=$tpMac, tpNet=$tpNet, tpVlanTci=$tpVlanTci, tpVlanTpid=$tpVlanTpid)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TpacketAuxdata> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TpacketAuxdata",
                    fields =
                        listOf(
                            FieldSpec("tpStatus", 4L, 4L),
                            FieldSpec("tpLen", 4L, 4L),
                            FieldSpec("tpSnaplen", 4L, 4L),
                            FieldSpec("tpMac", 2L, 2L),
                            FieldSpec("tpNet", 2L, 2L),
                            FieldSpec("tpVlanTci", 2L, 2L),
                            FieldSpec("tpVlanTpid", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    TpacketAuxdata(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U16).readNative(addr + 12L),
                        (PrimitiveLayouts.U16).readNative(addr + 14L),
                        (PrimitiveLayouts.U16).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 18L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.tpStatus)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.tpLen)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.tpSnaplen)
                    (PrimitiveLayouts.U16).writeNative(addr + 12L, value.tpMac)
                    (PrimitiveLayouts.U16).writeNative(addr + 14L, value.tpNet)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.tpVlanTci)
                    (PrimitiveLayouts.U16).writeNative(addr + 18L, value.tpVlanTpid)
                },
            )

        public fun typeLayout(): StructTypeLayout<TpacketAuxdata> = TYPE_LAYOUT
    }
}

public open class TpacketHdr(
    public var tpStatus: CUlong,
    public var tpLen: CUint,
    public var tpSnaplen: CUint,
    public var tpMac: CUshort,
    public var tpNet: CUshort,
    public var tpSec: CUint,
    public var tpUsec: CUint,
) {
    public open fun clone(): TpacketHdr = TpacketHdr(tpStatus, tpLen, tpSnaplen, tpMac, tpNet, tpSec, tpUsec)

    override fun toString(): String = "TpacketHdr(tpStatus=$tpStatus, tpLen=$tpLen, tpSnaplen=$tpSnaplen, tpMac=$tpMac, tpNet=$tpNet, tpSec=$tpSec, tpUsec=$tpUsec)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TpacketHdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TpacketHdr",
                    fields =
                        listOf(
                            FieldSpec("tpStatus", 8L, 8L),
                            FieldSpec("tpLen", 4L, 4L),
                            FieldSpec("tpSnaplen", 4L, 4L),
                            FieldSpec("tpMac", 2L, 2L),
                            FieldSpec("tpNet", 2L, 2L),
                            FieldSpec("tpSec", 4L, 4L),
                            FieldSpec("tpUsec", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    TpacketHdr(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U16).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 18L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.tpStatus)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.tpLen)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.tpSnaplen)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.tpMac)
                    (PrimitiveLayouts.U16).writeNative(addr + 18L, value.tpNet)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.tpSec)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.tpUsec)
                },
            )

        public fun typeLayout(): StructTypeLayout<TpacketHdr> = TYPE_LAYOUT
    }
}

public open class TpacketHdrVariant1(
    public var tpRxhash: U32,
    public var tpVlanTci: U32,
    public var tpVlanTpid: U16,
    public var tpPadding: U16,
) {
    public open fun clone(): TpacketHdrVariant1 = TpacketHdrVariant1(tpRxhash, tpVlanTci, tpVlanTpid, tpPadding)

    override fun toString(): String = "TpacketHdrVariant1(tpRxhash=$tpRxhash, tpVlanTci=$tpVlanTci, tpVlanTpid=$tpVlanTpid, tpPadding=$tpPadding)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TpacketHdrVariant1> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TpacketHdrVariant1",
                    fields =
                        listOf(
                            FieldSpec("tpRxhash", 4L, 4L),
                            FieldSpec("tpVlanTci", 4L, 4L),
                            FieldSpec("tpVlanTpid", 2L, 2L),
                            FieldSpec("tpPadding", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    TpacketHdrVariant1(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 8L),
                        (PrimitiveLayouts.U16).readNative(addr + 10L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.tpRxhash)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.tpVlanTci)
                    (PrimitiveLayouts.U16).writeNative(addr + 8L, value.tpVlanTpid)
                    (PrimitiveLayouts.U16).writeNative(addr + 10L, value.tpPadding)
                },
            )

        public fun typeLayout(): StructTypeLayout<TpacketHdrVariant1> = TYPE_LAYOUT
    }
}

public open class Tpacket2Hdr(
    public var tpStatus: U32,
    public var tpLen: U32,
    public var tpSnaplen: U32,
    public var tpMac: U16,
    public var tpNet: U16,
    public var tpSec: U32,
    public var tpNsec: U32,
    public var tpVlanTci: U16,
    public var tpVlanTpid: U16,
    public var tpPadding: UByteArray,
) {
    public open fun clone(): Tpacket2Hdr = Tpacket2Hdr(tpStatus, tpLen, tpSnaplen, tpMac, tpNet, tpSec, tpNsec, tpVlanTci, tpVlanTpid, tpPadding)

    override fun toString(): String = "Tpacket2Hdr(tpStatus=$tpStatus, tpLen=$tpLen, tpSnaplen=$tpSnaplen, tpMac=$tpMac, tpNet=$tpNet, tpSec=$tpSec, tpNsec=$tpNsec, tpVlanTci=$tpVlanTci, tpVlanTpid=$tpVlanTpid, tpPadding=$tpPadding)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Tpacket2Hdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Tpacket2Hdr",
                    fields =
                        listOf(
                            FieldSpec("tpStatus", 4L, 4L),
                            FieldSpec("tpLen", 4L, 4L),
                            FieldSpec("tpSnaplen", 4L, 4L),
                            FieldSpec("tpMac", 2L, 2L),
                            FieldSpec("tpNet", 2L, 2L),
                            FieldSpec("tpSec", 4L, 4L),
                            FieldSpec("tpNsec", 4L, 4L),
                            FieldSpec("tpVlanTci", 2L, 2L),
                            FieldSpec("tpVlanTpid", 2L, 2L),
                            FieldSpec("tpPadding", 4L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Tpacket2Hdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U16).readNative(addr + 12L),
                        (PrimitiveLayouts.U16).readNative(addr + 14L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U16).readNative(addr + 24L),
                        (PrimitiveLayouts.U16).readNative(addr + 26L),
                        (PrimitiveArrayLayouts.uByteArray(4)).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.tpStatus)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.tpLen)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.tpSnaplen)
                    (PrimitiveLayouts.U16).writeNative(addr + 12L, value.tpMac)
                    (PrimitiveLayouts.U16).writeNative(addr + 14L, value.tpNet)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.tpSec)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.tpNsec)
                    (PrimitiveLayouts.U16).writeNative(addr + 24L, value.tpVlanTci)
                    (PrimitiveLayouts.U16).writeNative(addr + 26L, value.tpVlanTpid)
                    (PrimitiveArrayLayouts.uByteArray(4)).writeNative(addr + 28L, value.tpPadding)
                },
            )

        public fun typeLayout(): StructTypeLayout<Tpacket2Hdr> = TYPE_LAYOUT
    }
}

public open class TpacketReq(
    public var tpBlockSize: CUint,
    public var tpBlockNr: CUint,
    public var tpFrameSize: CUint,
    public var tpFrameNr: CUint,
) {
    public open fun clone(): TpacketReq = TpacketReq(tpBlockSize, tpBlockNr, tpFrameSize, tpFrameNr)

    override fun toString(): String = "TpacketReq(tpBlockSize=$tpBlockSize, tpBlockNr=$tpBlockNr, tpFrameSize=$tpFrameSize, tpFrameNr=$tpFrameNr)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TpacketReq> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TpacketReq",
                    fields =
                        listOf(
                            FieldSpec("tpBlockSize", 4L, 4L),
                            FieldSpec("tpBlockNr", 4L, 4L),
                            FieldSpec("tpFrameSize", 4L, 4L),
                            FieldSpec("tpFrameNr", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    TpacketReq(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.tpBlockSize)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.tpBlockNr)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.tpFrameSize)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.tpFrameNr)
                },
            )

        public fun typeLayout(): StructTypeLayout<TpacketReq> = TYPE_LAYOUT
    }
}

public open class TpacketReq3(
    public var tpBlockSize: CUint,
    public var tpBlockNr: CUint,
    public var tpFrameSize: CUint,
    public var tpFrameNr: CUint,
    public var tpRetireBlkTov: CUint,
    public var tpSizeofPriv: CUint,
    public var tpFeatureReqWord: CUint,
) {
    public open fun clone(): TpacketReq3 = TpacketReq3(tpBlockSize, tpBlockNr, tpFrameSize, tpFrameNr, tpRetireBlkTov, tpSizeofPriv, tpFeatureReqWord)

    override fun toString(): String = "TpacketReq3(tpBlockSize=$tpBlockSize, tpBlockNr=$tpBlockNr, tpFrameSize=$tpFrameSize, tpFrameNr=$tpFrameNr, tpRetireBlkTov=$tpRetireBlkTov, tpSizeofPriv=$tpSizeofPriv, tpFeatureReqWord=$tpFeatureReqWord)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TpacketReq3> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TpacketReq3",
                    fields =
                        listOf(
                            FieldSpec("tpBlockSize", 4L, 4L),
                            FieldSpec("tpBlockNr", 4L, 4L),
                            FieldSpec("tpFrameSize", 4L, 4L),
                            FieldSpec("tpFrameNr", 4L, 4L),
                            FieldSpec("tpRetireBlkTov", 4L, 4L),
                            FieldSpec("tpSizeofPriv", 4L, 4L),
                            FieldSpec("tpFeatureReqWord", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    TpacketReq3(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.tpBlockSize)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.tpBlockNr)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.tpFrameSize)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.tpFrameNr)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.tpRetireBlkTov)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.tpSizeofPriv)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.tpFeatureReqWord)
                },
            )

        public fun typeLayout(): StructTypeLayout<TpacketReq3> = TYPE_LAYOUT
    }
}

public open class TpacketRolloverStats(
    public var tpAll: U64,
    public var tpHuge: U64,
    public var tpFailed: U64,
) {
    public open fun clone(): TpacketRolloverStats = TpacketRolloverStats(tpAll, tpHuge, tpFailed)

    override fun toString(): String = "TpacketRolloverStats(tpAll=$tpAll, tpHuge=$tpHuge, tpFailed=$tpFailed)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TpacketRolloverStats> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TpacketRolloverStats",
                    fields =
                        listOf(
                            FieldSpec("tpAll", 8L, 8L),
                            FieldSpec("tpHuge", 8L, 8L),
                            FieldSpec("tpFailed", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 8L,
                ),
                { addr ->
                    TpacketRolloverStats(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.tpAll)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.tpHuge)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.tpFailed)
                },
            )

        public fun typeLayout(): StructTypeLayout<TpacketRolloverStats> = TYPE_LAYOUT
    }
}

public open class TpacketStats(
    public var tpPackets: CUint,
    public var tpDrops: CUint,
) {
    public open fun clone(): TpacketStats = TpacketStats(tpPackets, tpDrops)

    override fun toString(): String = "TpacketStats(tpPackets=$tpPackets, tpDrops=$tpDrops)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TpacketStats> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TpacketStats",
                    fields =
                        listOf(
                            FieldSpec("tpPackets", 4L, 4L),
                            FieldSpec("tpDrops", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    TpacketStats(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.tpPackets)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.tpDrops)
                },
            )

        public fun typeLayout(): StructTypeLayout<TpacketStats> = TYPE_LAYOUT
    }
}

public open class TpacketStatsV3(
    public var tpPackets: CUint,
    public var tpDrops: CUint,
    public var tpFreezeQCnt: CUint,
) {
    public open fun clone(): TpacketStatsV3 = TpacketStatsV3(tpPackets, tpDrops, tpFreezeQCnt)

    override fun toString(): String = "TpacketStatsV3(tpPackets=$tpPackets, tpDrops=$tpDrops, tpFreezeQCnt=$tpFreezeQCnt)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TpacketStatsV3> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TpacketStatsV3",
                    fields =
                        listOf(
                            FieldSpec("tpPackets", 4L, 4L),
                            FieldSpec("tpDrops", 4L, 4L),
                            FieldSpec("tpFreezeQCnt", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    TpacketStatsV3(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.tpPackets)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.tpDrops)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.tpFreezeQCnt)
                },
            )

        public fun typeLayout(): StructTypeLayout<TpacketStatsV3> = TYPE_LAYOUT
    }
}

public open class Tpacket3Hdr(
    public var tpNextOffset: U32,
    public var tpSec: U32,
    public var tpNsec: U32,
    public var tpSnaplen: U32,
    public var tpLen: U32,
    public var tpStatus: U32,
    public var tpMac: U16,
    public var tpNet: U16,
    public var hv1: TpacketHdrVariant1,
    public var tpPadding: UByteArray,
) {
    public open fun clone(): Tpacket3Hdr = Tpacket3Hdr(tpNextOffset, tpSec, tpNsec, tpSnaplen, tpLen, tpStatus, tpMac, tpNet, hv1, tpPadding)

    override fun toString(): String = "Tpacket3Hdr(tpNextOffset=$tpNextOffset, tpSec=$tpSec, tpNsec=$tpNsec, tpSnaplen=$tpSnaplen, tpLen=$tpLen, tpStatus=$tpStatus, tpMac=$tpMac, tpNet=$tpNet, hv1=$hv1, tpPadding=$tpPadding)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Tpacket3Hdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Tpacket3Hdr",
                    fields =
                        listOf(
                            FieldSpec("tpNextOffset", 4L, 4L),
                            FieldSpec("tpSec", 4L, 4L),
                            FieldSpec("tpNsec", 4L, 4L),
                            FieldSpec("tpSnaplen", 4L, 4L),
                            FieldSpec("tpLen", 4L, 4L),
                            FieldSpec("tpStatus", 4L, 4L),
                            FieldSpec("tpMac", 2L, 2L),
                            FieldSpec("tpNet", 2L, 2L),
                            FieldSpec("hv1", 12L, 4L),
                            FieldSpec("tpPadding", 8L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Tpacket3Hdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U16).readNative(addr + 24L),
                        (PrimitiveLayouts.U16).readNative(addr + 26L),
                        (TpacketHdrVariant1.typeLayout()).readNative(addr + 28L),
                        (PrimitiveArrayLayouts.uByteArray(8)).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.tpNextOffset)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.tpSec)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.tpNsec)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.tpSnaplen)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.tpLen)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.tpStatus)
                    (PrimitiveLayouts.U16).writeNative(addr + 24L, value.tpMac)
                    (PrimitiveLayouts.U16).writeNative(addr + 26L, value.tpNet)
                    (TpacketHdrVariant1.typeLayout()).writeNative(addr + 28L, value.hv1)
                    (PrimitiveArrayLayouts.uByteArray(8)).writeNative(addr + 40L, value.tpPadding)
                },
            )

        public fun typeLayout(): StructTypeLayout<Tpacket3Hdr> = TYPE_LAYOUT
    }
}

public open class TpacketBdTs(
    public var tsSec: CUint,
    public var tsUsec: CUint,
) {
    public open fun clone(): TpacketBdTs = TpacketBdTs(tsSec, tsUsec)

    override fun toString(): String = "TpacketBdTs(tsSec=$tsSec, tsUsec=$tsUsec)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TpacketBdTs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TpacketBdTs",
                    fields =
                        listOf(
                            FieldSpec("tsSec", 4L, 4L),
                            FieldSpec("tsUsec", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    TpacketBdTs(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.tsSec)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.tsUsec)
                },
            )

        public fun typeLayout(): StructTypeLayout<TpacketBdTs> = TYPE_LAYOUT
    }
}

public open class TpacketHdrV1(
    public var blockStatus: U32,
    public var numPkts: U32,
    public var offsetToFirstPkt: U32,
    public var blkLen: U32,
    public var seqNum: U64,
    public var tsFirstPkt: TpacketBdTs,
    public var tsLastPkt: TpacketBdTs,
) {
    public open fun clone(): TpacketHdrV1 = TpacketHdrV1(blockStatus, numPkts, offsetToFirstPkt, blkLen, seqNum, tsFirstPkt, tsLastPkt)

    override fun toString(): String = "TpacketHdrV1(blockStatus=$blockStatus, numPkts=$numPkts, offsetToFirstPkt=$offsetToFirstPkt, blkLen=$blkLen, seqNum=$seqNum, tsFirstPkt=$tsFirstPkt, tsLastPkt=$tsLastPkt)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TpacketHdrV1> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TpacketHdrV1",
                    fields =
                        listOf(
                            FieldSpec("blockStatus", 4L, 4L),
                            FieldSpec("numPkts", 4L, 4L),
                            FieldSpec("offsetToFirstPkt", 4L, 4L),
                            FieldSpec("blkLen", 4L, 4L),
                            FieldSpec("seqNum", 8L, 8L),
                            FieldSpec("tsFirstPkt", 8L, 4L),
                            FieldSpec("tsLastPkt", 8L, 4L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 8L,
                ),
                { addr ->
                    TpacketHdrV1(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (TpacketBdTs.typeLayout()).readNative(addr + 24L),
                        (TpacketBdTs.typeLayout()).readNative(addr + 32L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.blockStatus)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.numPkts)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.offsetToFirstPkt)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.blkLen)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.seqNum)
                    (TpacketBdTs.typeLayout()).writeNative(addr + 24L, value.tsFirstPkt)
                    (TpacketBdTs.typeLayout()).writeNative(addr + 32L, value.tsLastPkt)
                },
            )

        public fun typeLayout(): StructTypeLayout<TpacketHdrV1> = TYPE_LAYOUT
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

public open class InputEvent(
    // Note(1.0): Change to the commented variant, see https://github.com/rust-lang/libc/pull/4148#discussionR1857511742
    public var time: Timeval,
    public var type: U16,
    public var code: U16,
    public var value: S32,
) {
    public open fun clone(): InputEvent = InputEvent(time, type, code, value)

    override fun toString(): String = "InputEvent(time=$time, type=$type, code=$code, value=$value)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InputEvent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InputEvent",
                    fields =
                        listOf(
                            FieldSpec("time", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("type", 2L, 2L),
                            FieldSpec("code", 2L, 2L),
                            FieldSpec("value", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InputEvent(
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("type")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("code")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value")),
                    )
                },
                { addr, value ->
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time"), value.time)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("type"), value.type)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("code"), value.code)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value"), value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<InputEvent> = TYPE_LAYOUT
    }
}

public open class InputId(
    public var bustype: U16,
    public var vendor: U16,
    public var product: U16,
    public var version: U16,
) {
    public open fun clone(): InputId = InputId(bustype, vendor, product, version)

    override fun toString(): String = "InputId(bustype=$bustype, vendor=$vendor, product=$product, version=$version)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InputId> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InputId",
                    fields =
                        listOf(
                            FieldSpec("bustype", 2L, 2L),
                            FieldSpec("vendor", 2L, 2L),
                            FieldSpec("product", 2L, 2L),
                            FieldSpec("version", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InputId(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.bustype)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.vendor)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.product)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.version)
                },
            )

        public fun typeLayout(): StructTypeLayout<InputId> = TYPE_LAYOUT
    }
}

public open class InputAbsinfo(
    public var value: S32,
    public var minimum: S32,
    public var maximum: S32,
    public var fuzz: S32,
    public var flat: S32,
    public var resolution: S32,
) {
    public open fun clone(): InputAbsinfo = InputAbsinfo(value, minimum, maximum, fuzz, flat, resolution)

    override fun toString(): String = "InputAbsinfo(value=$value, minimum=$minimum, maximum=$maximum, fuzz=$fuzz, flat=$flat, resolution=$resolution)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InputAbsinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InputAbsinfo",
                    fields =
                        listOf(
                            FieldSpec("value", 4L, 4L),
                            FieldSpec("minimum", 4L, 4L),
                            FieldSpec("maximum", 4L, 4L),
                            FieldSpec("fuzz", 4L, 4L),
                            FieldSpec("flat", 4L, 4L),
                            FieldSpec("resolution", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InputAbsinfo(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.value)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.minimum)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.maximum)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.fuzz)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.flat)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.resolution)
                },
            )

        public fun typeLayout(): StructTypeLayout<InputAbsinfo> = TYPE_LAYOUT
    }
}

public open class InputKeymapEntry(
    public var flags: U8,
    public var len: U8,
    public var index: U16,
    public var keycode: U32,
    public var scancode: UByteArray,
) {
    public open fun clone(): InputKeymapEntry = InputKeymapEntry(flags, len, index, keycode, scancode)

    override fun toString(): String = "InputKeymapEntry(flags=$flags, len=$len, index=$index, keycode=$keycode, scancode=$scancode)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InputKeymapEntry> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InputKeymapEntry",
                    fields =
                        listOf(
                            FieldSpec("flags", 1L, 1L),
                            FieldSpec("len", 1L, 1L),
                            FieldSpec("index", 2L, 2L),
                            FieldSpec("keycode", 4L, 4L),
                            FieldSpec("scancode", 32L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InputKeymapEntry(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.flags)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.len)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.index)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.keycode)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + 8L, value.scancode)
                },
            )

        public fun typeLayout(): StructTypeLayout<InputKeymapEntry> = TYPE_LAYOUT
    }
}

public open class InputMask(
    public var type: U32,
    public var codesSize: U32,
    public var codesPtr: U64,
) {
    public open fun clone(): InputMask = InputMask(type, codesSize, codesPtr)

    override fun toString(): String = "InputMask(type=$type, codesSize=$codesSize, codesPtr=$codesPtr)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InputMask> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InputMask",
                    fields =
                        listOf(
                            FieldSpec("type", 4L, 4L),
                            FieldSpec("codesSize", 4L, 4L),
                            FieldSpec("codesPtr", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InputMask(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.type)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.codesSize)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.codesPtr)
                },
            )

        public fun typeLayout(): StructTypeLayout<InputMask> = TYPE_LAYOUT
    }
}

public open class FfReplay(
    public var length: U16,
    public var delay: U16,
) {
    public open fun clone(): FfReplay = FfReplay(length, delay)

    override fun toString(): String = "FfReplay(length=$length, delay=$delay)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfReplay> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfReplay",
                    fields =
                        listOf(
                            FieldSpec("length", 2L, 2L),
                            FieldSpec("delay", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfReplay(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.length)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.delay)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfReplay> = TYPE_LAYOUT
    }
}

public open class FfTrigger(
    public var button: U16,
    public var interval: U16,
) {
    public open fun clone(): FfTrigger = FfTrigger(button, interval)

    override fun toString(): String = "FfTrigger(button=$button, interval=$interval)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfTrigger> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfTrigger",
                    fields =
                        listOf(
                            FieldSpec("button", 2L, 2L),
                            FieldSpec("interval", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfTrigger(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.button)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.interval)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfTrigger> = TYPE_LAYOUT
    }
}

public open class FfEnvelope(
    public var attackLength: U16,
    public var attackLevel: U16,
    public var fadeLength: U16,
    public var fadeLevel: U16,
) {
    public open fun clone(): FfEnvelope = FfEnvelope(attackLength, attackLevel, fadeLength, fadeLevel)

    override fun toString(): String = "FfEnvelope(attackLength=$attackLength, attackLevel=$attackLevel, fadeLength=$fadeLength, fadeLevel=$fadeLevel)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfEnvelope> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfEnvelope",
                    fields =
                        listOf(
                            FieldSpec("attackLength", 2L, 2L),
                            FieldSpec("attackLevel", 2L, 2L),
                            FieldSpec("fadeLength", 2L, 2L),
                            FieldSpec("fadeLevel", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfEnvelope(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.attackLength)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.attackLevel)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.fadeLength)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.fadeLevel)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfEnvelope> = TYPE_LAYOUT
    }
}

public open class FfConstantEffect(
    public var level: S16,
    public var envelope: FfEnvelope,
) {
    public open fun clone(): FfConstantEffect = FfConstantEffect(level, envelope)

    override fun toString(): String = "FfConstantEffect(level=$level, envelope=$envelope)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfConstantEffect> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfConstantEffect",
                    fields =
                        listOf(
                            FieldSpec("level", 2L, 2L),
                            FieldSpec("envelope", 8L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfConstantEffect(
                        (PrimitiveLayouts.I16).readNative(addr),
                        (FfEnvelope.typeLayout()).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I16).writeNative(addr, value.level)
                    (FfEnvelope.typeLayout()).writeNative(addr + 2L, value.envelope)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfConstantEffect> = TYPE_LAYOUT
    }
}

public open class FfRampEffect(
    public var startLevel: S16,
    public var endLevel: S16,
    public var envelope: FfEnvelope,
) {
    public open fun clone(): FfRampEffect = FfRampEffect(startLevel, endLevel, envelope)

    override fun toString(): String = "FfRampEffect(startLevel=$startLevel, endLevel=$endLevel, envelope=$envelope)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfRampEffect> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfRampEffect",
                    fields =
                        listOf(
                            FieldSpec("startLevel", 2L, 2L),
                            FieldSpec("endLevel", 2L, 2L),
                            FieldSpec("envelope", 8L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfRampEffect(
                        (PrimitiveLayouts.I16).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 2L),
                        (FfEnvelope.typeLayout()).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I16).writeNative(addr, value.startLevel)
                    (PrimitiveLayouts.I16).writeNative(addr + 2L, value.endLevel)
                    (FfEnvelope.typeLayout()).writeNative(addr + 4L, value.envelope)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfRampEffect> = TYPE_LAYOUT
    }
}

public open class FfConditionEffect(
    public var rightSaturation: U16,
    public var leftSaturation: U16,
    public var rightCoeff: S16,
    public var leftCoeff: S16,
    public var deadband: U16,
    public var center: S16,
) {
    public open fun clone(): FfConditionEffect = FfConditionEffect(rightSaturation, leftSaturation, rightCoeff, leftCoeff, deadband, center)

    override fun toString(): String = "FfConditionEffect(rightSaturation=$rightSaturation, leftSaturation=$leftSaturation, rightCoeff=$rightCoeff, leftCoeff=$leftCoeff, deadband=$deadband, center=$center)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfConditionEffect> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfConditionEffect",
                    fields =
                        listOf(
                            FieldSpec("rightSaturation", 2L, 2L),
                            FieldSpec("leftSaturation", 2L, 2L),
                            FieldSpec("rightCoeff", 2L, 2L),
                            FieldSpec("leftCoeff", 2L, 2L),
                            FieldSpec("deadband", 2L, 2L),
                            FieldSpec("center", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfConditionEffect(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.I16).readNative(addr + 4L),
                        (PrimitiveLayouts.I16).readNative(addr + 6L),
                        (PrimitiveLayouts.U16).readNative(addr + 8L),
                        (PrimitiveLayouts.I16).readNative(addr + 10L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.rightSaturation)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.leftSaturation)
                    (PrimitiveLayouts.I16).writeNative(addr + 4L, value.rightCoeff)
                    (PrimitiveLayouts.I16).writeNative(addr + 6L, value.leftCoeff)
                    (PrimitiveLayouts.U16).writeNative(addr + 8L, value.deadband)
                    (PrimitiveLayouts.I16).writeNative(addr + 10L, value.center)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfConditionEffect> = TYPE_LAYOUT
    }
}

public open class FfPeriodicEffect internal constructor(
    public var waveform: U16,
    public var period: U16,
    public var magnitude: S16,
    public var offset: S16,
    public var phase: U16,
    public var envelope: FfEnvelope,
    public var customLen: U32,
    customDataCtorArg: MutPtr,
) {
    public var customData: MutPtr = customDataCtorArg
        internal set

    public open fun clone(): FfPeriodicEffect = FfPeriodicEffect(waveform, period, magnitude, offset, phase, envelope, customLen, customData)

    override fun toString(): String = "FfPeriodicEffect(waveform=$waveform, period=$period, magnitude=$magnitude, offset=$offset, phase=$phase, envelope=$envelope, customLen=$customLen, customData=$customData)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfPeriodicEffect> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfPeriodicEffect",
                    fields =
                        listOf(
                            FieldSpec("waveform", 2L, 2L),
                            FieldSpec("period", 2L, 2L),
                            FieldSpec("magnitude", 2L, 2L),
                            FieldSpec("offset", 2L, 2L),
                            FieldSpec("phase", 2L, 2L),
                            FieldSpec("envelope", 8L, 2L),
                            FieldSpec("customLen", 4L, 4L),
                            FieldSpec("customData", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfPeriodicEffect(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.I16).readNative(addr + 4L),
                        (PrimitiveLayouts.I16).readNative(addr + 6L),
                        (PrimitiveLayouts.U16).readNative(addr + 8L),
                        (FfEnvelope.typeLayout()).readNative(addr + 10L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.waveform)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.period)
                    (PrimitiveLayouts.I16).writeNative(addr + 4L, value.magnitude)
                    (PrimitiveLayouts.I16).writeNative(addr + 6L, value.offset)
                    (PrimitiveLayouts.U16).writeNative(addr + 8L, value.phase)
                    (FfEnvelope.typeLayout()).writeNative(addr + 10L, value.envelope)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.customLen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.customData)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfPeriodicEffect> = TYPE_LAYOUT

        public operator fun invoke(
            waveform: U16,
            period: U16,
            magnitude: S16,
            offset: S16,
            phase: U16,
            envelope: FfEnvelope,
            customLen: U32,
            customData: MutPtr,
        ): FfPeriodicEffect =
            FfPeriodicEffect(
                waveform = waveform,
                period = period,
                magnitude = magnitude,
                offset = offset,
                phase = phase,
                envelope = envelope,
                customLen = customLen,
                customDataCtorArg = customData,
            )
    }
}

public open class FfRumbleEffect(
    public var strongMagnitude: U16,
    public var weakMagnitude: U16,
) {
    public open fun clone(): FfRumbleEffect = FfRumbleEffect(strongMagnitude, weakMagnitude)

    override fun toString(): String = "FfRumbleEffect(strongMagnitude=$strongMagnitude, weakMagnitude=$weakMagnitude)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfRumbleEffect> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfRumbleEffect",
                    fields =
                        listOf(
                            FieldSpec("strongMagnitude", 2L, 2L),
                            FieldSpec("weakMagnitude", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfRumbleEffect(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.strongMagnitude)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.weakMagnitude)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfRumbleEffect> = TYPE_LAYOUT
    }
}

public open class FfEffect(
    public var type: U16,
    public var id: S16,
    public var direction: U16,
    public var trigger: FfTrigger,
    public var replay: FfReplay,
    // Note(1.0): this is actually a union
    public var u: ULongArray,
) {
    public open fun clone(): FfEffect = FfEffect(type, id, direction, trigger, replay, u)

    override fun toString(): String = "FfEffect(type=$type, id=$id, direction=$direction, trigger=$trigger, replay=$replay, u=$u)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfEffect> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfEffect",
                    fields =
                        listOf(
                            FieldSpec("type", 2L, 2L),
                            FieldSpec("id", 2L, 2L),
                            FieldSpec("direction", 2L, 2L),
                            FieldSpec("trigger", 4L, 2L),
                            FieldSpec("replay", 4L, 2L),
                            FieldSpec("u", 32L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfEffect(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (FfTrigger.typeLayout()).readNative(addr + 6L),
                        (FfReplay.typeLayout()).readNative(addr + 10L),
                        (PrimitiveArrayLayouts.uLongArray(4)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.type)
                    (PrimitiveLayouts.I16).writeNative(addr + 2L, value.id)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.direction)
                    (FfTrigger.typeLayout()).writeNative(addr + 6L, value.trigger)
                    (FfReplay.typeLayout()).writeNative(addr + 10L, value.replay)
                    (PrimitiveArrayLayouts.uLongArray(4)).writeNative(addr + 16L, value.u)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfEffect> = TYPE_LAYOUT
    }
}

public open class UinputFfUpload(
    public var requestId: U32,
    public var retval: S32,
    public var effect: FfEffect,
    public var old: FfEffect,
) {
    public open fun clone(): UinputFfUpload = UinputFfUpload(requestId, retval, effect, old)

    override fun toString(): String = "UinputFfUpload(requestId=$requestId, retval=$retval, effect=$effect, old=$old)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UinputFfUpload> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UinputFfUpload",
                    fields =
                        listOf(
                            FieldSpec("requestId", 4L, 4L),
                            FieldSpec("retval", 4L, 4L),
                            FieldSpec("effect", 48L, 8L),
                            FieldSpec("old", 48L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UinputFfUpload(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (FfEffect.typeLayout()).readNative(addr + 8L),
                        (FfEffect.typeLayout()).readNative(addr + 56L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.requestId)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.retval)
                    (FfEffect.typeLayout()).writeNative(addr + 8L, value.effect)
                    (FfEffect.typeLayout()).writeNative(addr + 56L, value.old)
                },
            )

        public fun typeLayout(): StructTypeLayout<UinputFfUpload> = TYPE_LAYOUT
    }
}

public open class UinputFfErase(
    public var requestId: U32,
    public var retval: S32,
    public var effectId: U32,
) {
    public open fun clone(): UinputFfErase = UinputFfErase(requestId, retval, effectId)

    override fun toString(): String = "UinputFfErase(requestId=$requestId, retval=$retval, effectId=$effectId)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UinputFfErase> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UinputFfErase",
                    fields =
                        listOf(
                            FieldSpec("requestId", 4L, 4L),
                            FieldSpec("retval", 4L, 4L),
                            FieldSpec("effectId", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UinputFfErase(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.requestId)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.retval)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.effectId)
                },
            )

        public fun typeLayout(): StructTypeLayout<UinputFfErase> = TYPE_LAYOUT
    }
}

public open class UinputAbsSetup(
    public var code: U16,
    public var absinfo: InputAbsinfo,
) {
    public open fun clone(): UinputAbsSetup = UinputAbsSetup(code, absinfo)

    override fun toString(): String = "UinputAbsSetup(code=$code, absinfo=$absinfo)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UinputAbsSetup> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UinputAbsSetup",
                    fields =
                        listOf(
                            FieldSpec("code", 2L, 2L),
                            FieldSpec("absinfo", 24L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UinputAbsSetup(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (InputAbsinfo.typeLayout()).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.code)
                    (InputAbsinfo.typeLayout()).writeNative(addr + 4L, value.absinfo)
                },
            )

        public fun typeLayout(): StructTypeLayout<UinputAbsSetup> = TYPE_LAYOUT
    }
}

public open class CAnonymousKernelFsidT(
    public var value: IntArray,
) {
    public open fun clone(): CAnonymousKernelFsidT = CAnonymousKernelFsidT(value)

    override fun toString(): String = "CAnonymousKernelFsidT(value=$value)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousKernelFsidT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousKernelFsidT",
                    fields =
                        listOf(
                            FieldSpec("value", 8L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousKernelFsidT(
                        (PrimitiveArrayLayouts.intArray(2)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.intArray(2)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousKernelFsidT> = TYPE_LAYOUT
    }
}

public open class PosixSpawnFileActionsT internal constructor(
    public var allocated: CInt,
    public var used: CInt,
    actionsCtorArg: MutPtr,
    public var pad: IntArray,
) {
    public var actions: MutPtr = actionsCtorArg
        internal set

    public open fun clone(): PosixSpawnFileActionsT = PosixSpawnFileActionsT(allocated, used, actions, pad)

    override fun toString(): String = "PosixSpawnFileActionsT(allocated=$allocated, used=$used, actions=$actions, pad=$pad)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PosixSpawnFileActionsT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PosixSpawnFileActionsT",
                    fields =
                        listOf(
                            FieldSpec("allocated", 4L, 4L),
                            FieldSpec("used", 4L, 4L),
                            FieldSpec("actions", 8L, 8L),
                            FieldSpec("pad", 64L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PosixSpawnFileActionsT(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.intArray(16)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.allocated)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.used)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.actions)
                    (PrimitiveArrayLayouts.intArray(16)).writeNative(addr + 16L, value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<PosixSpawnFileActionsT> = TYPE_LAYOUT

        public operator fun invoke(
            allocated: CInt,
            used: CInt,
            actions: MutPtr,
            pad: IntArray,
        ): PosixSpawnFileActionsT =
            PosixSpawnFileActionsT(
                allocated = allocated,
                used = used,
                actionsCtorArg = actions,
                pad = pad,
            )
    }
}

public open class PosixSpawnattrT(
    public var flags: CShort,
    public var pgrp: PidT,
    public var sd: SigsetT,
    public var ss: SigsetT,
    public var prio: CInt,
    public var sp: SchedParam,
    public var policy: CInt,
    public var pad: IntArray,
) {
    public open fun clone(): PosixSpawnattrT = PosixSpawnattrT(flags, pgrp, sd, ss, prio, sp, policy, pad)

    override fun toString(): String = "PosixSpawnattrT(flags=$flags, pgrp=$pgrp, sd=$sd, ss=$ss, prio=$prio, sp=$sp, policy=$policy, pad=$pad)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PosixSpawnattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PosixSpawnattrT",
                    fields =
                        listOf(
                            FieldSpec("flags", 2L, 2L),
                            FieldSpec("pgrp", 4L, 4L),
                            FieldSpec("sd", SigsetT.typeLayout().sizeBytes, SigsetT.typeLayout().alignBytes),
                            FieldSpec("ss", SigsetT.typeLayout().sizeBytes, SigsetT.typeLayout().alignBytes),
                            FieldSpec("prio", 4L, 4L),
                            FieldSpec("sp", SchedParam.typeLayout().sizeBytes, SchedParam.typeLayout().alignBytes),
                            FieldSpec("policy", 4L, 4L),
                            FieldSpec("pad", 64L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PosixSpawnattrT(
                        (PrimitiveLayouts.I16).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sd")),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ss")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("prio")),
                        (SchedParam.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sp")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("policy")),
                        (PrimitiveArrayLayouts.intArray(16)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I16).writeNative(addr, value.flags)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.pgrp)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sd"), value.sd)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ss"), value.ss)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("prio"), value.prio)
                    (SchedParam.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sp"), value.sp)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("policy"), value.policy)
                    (PrimitiveArrayLayouts.intArray(16)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad"), value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<PosixSpawnattrT> = TYPE_LAYOUT
    }
}

public open class Genlmsghdr(
    public var cmd: UByte,
    public var version: UByte,
    public var reserved: UShort,
) {
    public open fun clone(): Genlmsghdr = Genlmsghdr(cmd, version, reserved)

    override fun toString(): String = "Genlmsghdr(cmd=$cmd, version=$version, reserved=$reserved)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Genlmsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Genlmsghdr",
                    fields =
                        listOf(
                            FieldSpec("cmd", 1L, 1L),
                            FieldSpec("version", 1L, 1L),
                            FieldSpec("reserved", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Genlmsghdr(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.cmd)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.version)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Genlmsghdr> = TYPE_LAYOUT
    }
}

public open class InotifyEvent(
    public var wd: CInt,
    public var mask: UInt,
    public var cookie: UInt,
    public var len: UInt,
) {
    public open fun clone(): InotifyEvent = InotifyEvent(wd, mask, cookie, len)

    override fun toString(): String = "InotifyEvent(wd=$wd, mask=$mask, cookie=$cookie, len=$len)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InotifyEvent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InotifyEvent",
                    fields =
                        listOf(
                            FieldSpec("wd", 4L, 4L),
                            FieldSpec("mask", 4L, 4L),
                            FieldSpec("cookie", 4L, 4L),
                            FieldSpec("len", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InotifyEvent(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.wd)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.mask)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.cookie)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.len)
                },
            )

        public fun typeLayout(): StructTypeLayout<InotifyEvent> = TYPE_LAYOUT
    }
}

public open class FanotifyResponse(
    public var fd: CInt,
    public var response: U32,
) {
    public open fun clone(): FanotifyResponse = FanotifyResponse(fd, response)

    override fun toString(): String = "FanotifyResponse(fd=$fd, response=$response)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FanotifyResponse> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FanotifyResponse",
                    fields =
                        listOf(
                            FieldSpec("fd", 4L, 4L),
                            FieldSpec("response", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FanotifyResponse(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.fd)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.response)
                },
            )

        public fun typeLayout(): StructTypeLayout<FanotifyResponse> = TYPE_LAYOUT
    }
}

public open class FanotifyEventInfoHeader(
    public var infoType: U8,
    public var pad: U8,
    public var len: U16,
) {
    public open fun clone(): FanotifyEventInfoHeader = FanotifyEventInfoHeader(infoType, pad, len)

    override fun toString(): String = "FanotifyEventInfoHeader(infoType=$infoType, pad=$pad, len=$len)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FanotifyEventInfoHeader> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FanotifyEventInfoHeader",
                    fields =
                        listOf(
                            FieldSpec("infoType", 1L, 1L),
                            FieldSpec("pad", 1L, 1L),
                            FieldSpec("len", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FanotifyEventInfoHeader(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.infoType)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.pad)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.len)
                },
            )

        public fun typeLayout(): StructTypeLayout<FanotifyEventInfoHeader> = TYPE_LAYOUT
    }
}

public open class FanotifyEventInfoFid(
    public var hdr: FanotifyEventInfoHeader,
    public var fsid: KernelFsidT,
    public var handle: UByteArray,
) {
    public open fun clone(): FanotifyEventInfoFid = FanotifyEventInfoFid(hdr, fsid, handle)

    override fun toString(): String = "FanotifyEventInfoFid(hdr=$hdr, fsid=$fsid, handle=$handle)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FanotifyEventInfoFid> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FanotifyEventInfoFid",
                    fields =
                        listOf(
                            FieldSpec("hdr", 4L, 2L),
                            FieldSpec("fsid", 8L, 4L),
                            FieldSpec("handle", 0L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FanotifyEventInfoFid(
                        (FanotifyEventInfoHeader.typeLayout()).readNative(addr),
                        (CAnonymousKernelFsidT.typeLayout()).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uByteArray(0)).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (FanotifyEventInfoHeader.typeLayout()).writeNative(addr, value.hdr)
                    (CAnonymousKernelFsidT.typeLayout()).writeNative(addr + 4L, value.fsid)
                    (PrimitiveArrayLayouts.uByteArray(0)).writeNative(addr + 12L, value.handle)
                },
            )

        public fun typeLayout(): StructTypeLayout<FanotifyEventInfoFid> = TYPE_LAYOUT
    }
}

public open class SockaddrVm(
    public var svmFamily: SaFamilyT,
    public var svmReserved1: CUshort,
    public var svmPort: CUint,
    public var svmCid: CUint,
    public var svmZero: UByteArray,
) {
    public open fun clone(): SockaddrVm = SockaddrVm(svmFamily, svmReserved1, svmPort, svmCid, svmZero)

    override fun toString(): String = "SockaddrVm(svmFamily=$svmFamily, svmReserved1=$svmReserved1, svmPort=$svmPort, svmCid=$svmCid, svmZero=$svmZero)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrVm> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrVm",
                    fields =
                        listOf(
                            FieldSpec("svmFamily", 2L, 2L),
                            FieldSpec("svmReserved1", 2L, 2L),
                            FieldSpec("svmPort", 4L, 4L),
                            FieldSpec("svmCid", 4L, 4L),
                            FieldSpec("svmZero", 4L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrVm(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uByteArray(4)).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.svmFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.svmReserved1)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.svmPort)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.svmCid)
                    (PrimitiveArrayLayouts.uByteArray(4)).writeNative(addr + 12L, value.svmZero)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrVm> = TYPE_LAYOUT
    }
}

public open class SockExtendedErr(
    public var eeErrno: UInt,
    public var eeOrigin: UByte,
    public var eeType: UByte,
    public var eeCode: UByte,
    public var eePad: UByte,
    public var eeInfo: UInt,
    public var eeData: UInt,
) {
    public open fun clone(): SockExtendedErr = SockExtendedErr(eeErrno, eeOrigin, eeType, eeCode, eePad, eeInfo, eeData)

    override fun toString(): String = "SockExtendedErr(eeErrno=$eeErrno, eeOrigin=$eeOrigin, eeType=$eeType, eeCode=$eeCode, eePad=$eePad, eeInfo=$eeInfo, eeData=$eeData)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockExtendedErr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockExtendedErr",
                    fields =
                        listOf(
                            FieldSpec("eeErrno", 4L, 4L),
                            FieldSpec("eeOrigin", 1L, 1L),
                            FieldSpec("eeType", 1L, 1L),
                            FieldSpec("eeCode", 1L, 1L),
                            FieldSpec("eePad", 1L, 1L),
                            FieldSpec("eeInfo", 4L, 4L),
                            FieldSpec("eeData", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockExtendedErr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 4L),
                        (PrimitiveLayouts.U8).readNative(addr + 5L),
                        (PrimitiveLayouts.U8).readNative(addr + 6L),
                        (PrimitiveLayouts.U8).readNative(addr + 7L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.eeErrno)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.eeOrigin)
                    (PrimitiveLayouts.U8).writeNative(addr + 5L, value.eeType)
                    (PrimitiveLayouts.U8).writeNative(addr + 6L, value.eeCode)
                    (PrimitiveLayouts.U8).writeNative(addr + 7L, value.eePad)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.eeInfo)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.eeData)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockExtendedErr> = TYPE_LAYOUT
    }
}

// linux/seccomp.h
public open class SeccompData(
    public var nr: CInt,
    public var arch: U32,
    public var instructionPointer: U64,
    public var args: ULongArray,
) {
    public open fun clone(): SeccompData = SeccompData(nr, arch, instructionPointer, args)

    override fun toString(): String = "SeccompData(nr=$nr, arch=$arch, instructionPointer=$instructionPointer, args=$args)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SeccompData> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SeccompData",
                    fields =
                        listOf(
                            FieldSpec("nr", 4L, 4L),
                            FieldSpec("arch", 4L, 4L),
                            FieldSpec("instructionPointer", 8L, 8L),
                            FieldSpec("args", 48L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SeccompData(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uLongArray(6)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.nr)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.arch)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.instructionPointer)
                    (PrimitiveArrayLayouts.uLongArray(6)).writeNative(addr + 16L, value.args)
                },
            )

        public fun typeLayout(): StructTypeLayout<SeccompData> = TYPE_LAYOUT
    }
}

public open class SeccompNotifSizes(
    public var seccompNotif: U16,
    public var seccompNotifResp: U16,
    public var seccompData: U16,
) {
    public open fun clone(): SeccompNotifSizes = SeccompNotifSizes(seccompNotif, seccompNotifResp, seccompData)

    override fun toString(): String = "SeccompNotifSizes(seccompNotif=$seccompNotif, seccompNotifResp=$seccompNotifResp, seccompData=$seccompData)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SeccompNotifSizes> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SeccompNotifSizes",
                    fields =
                        listOf(
                            FieldSpec("seccompNotif", 2L, 2L),
                            FieldSpec("seccompNotifResp", 2L, 2L),
                            FieldSpec("seccompData", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SeccompNotifSizes(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.seccompNotif)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.seccompNotifResp)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.seccompData)
                },
            )

        public fun typeLayout(): StructTypeLayout<SeccompNotifSizes> = TYPE_LAYOUT
    }
}

public open class SeccompNotif(
    public var id: U64,
    public var pid: U32,
    public var flags: U32,
    public var data: SeccompData,
) {
    public open fun clone(): SeccompNotif = SeccompNotif(id, pid, flags, data)

    override fun toString(): String = "SeccompNotif(id=$id, pid=$pid, flags=$flags, data=$data)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SeccompNotif> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SeccompNotif",
                    fields =
                        listOf(
                            FieldSpec("id", 8L, 8L),
                            FieldSpec("pid", 4L, 4L),
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("data", 64L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SeccompNotif(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (SeccompData.typeLayout()).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.id)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.pid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.flags)
                    (SeccompData.typeLayout()).writeNative(addr + 16L, value.data)
                },
            )

        public fun typeLayout(): StructTypeLayout<SeccompNotif> = TYPE_LAYOUT
    }
}

public open class SeccompNotifResp(
    public var id: U64,
    public var value: S64,
    public var error: S32,
    public var flags: U32,
) {
    public open fun clone(): SeccompNotifResp = SeccompNotifResp(id, value, error, flags)

    override fun toString(): String = "SeccompNotifResp(id=$id, value=$value, error=$error, flags=$flags)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SeccompNotifResp> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SeccompNotifResp",
                    fields =
                        listOf(
                            FieldSpec("id", 8L, 8L),
                            FieldSpec("value", 8L, 8L),
                            FieldSpec("error", 4L, 4L),
                            FieldSpec("flags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SeccompNotifResp(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.id)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.value)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.error)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.flags)
                },
            )

        public fun typeLayout(): StructTypeLayout<SeccompNotifResp> = TYPE_LAYOUT
    }
}

public open class SeccompNotifAddfd(
    public var id: U64,
    public var flags: U32,
    public var srcfd: U32,
    public var newfd: U32,
    public var newfdFlags: U32,
) {
    public open fun clone(): SeccompNotifAddfd = SeccompNotifAddfd(id, flags, srcfd, newfd, newfdFlags)

    override fun toString(): String = "SeccompNotifAddfd(id=$id, flags=$flags, srcfd=$srcfd, newfd=$newfd, newfdFlags=$newfdFlags)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SeccompNotifAddfd> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SeccompNotifAddfd",
                    fields =
                        listOf(
                            FieldSpec("id", 8L, 8L),
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("srcfd", 4L, 4L),
                            FieldSpec("newfd", 4L, 4L),
                            FieldSpec("newfdFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SeccompNotifAddfd(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.id)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.flags)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.srcfd)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.newfd)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.newfdFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<SeccompNotifAddfd> = TYPE_LAYOUT
    }
}

public open class In6Ifreq(
    public var ifr6Addr: In6Addr,
    public var ifr6Prefixlen: UInt,
    public var ifr6Ifindex: CInt,
) {
    public open fun clone(): In6Ifreq = In6Ifreq(ifr6Addr, ifr6Prefixlen, ifr6Ifindex)

    override fun toString(): String = "In6Ifreq(ifr6Addr=$ifr6Addr, ifr6Prefixlen=$ifr6Prefixlen, ifr6Ifindex=$ifr6Ifindex)"

    public companion object
}

public open class OpenHow(
    public var flags: U64,
    public var mode: U64,
    public var resolve: U64,
) {
    public open fun clone(): OpenHow = OpenHow(flags, mode, resolve)

    override fun toString(): String = "OpenHow(flags=$flags, mode=$mode, resolve=$resolve)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<OpenHow> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "OpenHow",
                    fields =
                        listOf(
                            FieldSpec("flags", 8L, 8L),
                            FieldSpec("mode", 8L, 8L),
                            FieldSpec("resolve", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    OpenHow(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.flags)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.mode)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.resolve)
                },
            )

        public fun typeLayout(): StructTypeLayout<OpenHow> = TYPE_LAYOUT
    }
}

// linux/ptpClock.h
public open class PtpClockTime(
    public var sec: S64,
    public var nsec: U32,
    public var reserved: U32,
) {
    public open fun clone(): PtpClockTime = PtpClockTime(sec, nsec, reserved)

    override fun toString(): String = "PtpClockTime(sec=$sec, nsec=$nsec, reserved=$reserved)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtpClockTime> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtpClockTime",
                    fields =
                        listOf(
                            FieldSpec("sec", 8L, 8L),
                            FieldSpec("nsec", 4L, 4L),
                            FieldSpec("reserved", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtpClockTime(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.sec)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.nsec)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtpClockTime> = TYPE_LAYOUT
    }
}

public open class PtpExttsRequest(
    public var index: CUint,
    public var flags: CUint,
    public var rsv: UIntArray,
) {
    public open fun clone(): PtpExttsRequest = PtpExttsRequest(index, flags, rsv)

    override fun toString(): String = "PtpExttsRequest(index=$index, flags=$flags, rsv=$rsv)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtpExttsRequest> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtpExttsRequest",
                    fields =
                        listOf(
                            FieldSpec("index", 4L, 4L),
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("rsv", 8L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtpExttsRequest(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uIntArray(2)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.index)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.flags)
                    (PrimitiveArrayLayouts.uIntArray(2)).writeNative(addr + 8L, value.rsv)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtpExttsRequest> = TYPE_LAYOUT
    }
}

public open class PtpSysOffsetExtended(
    public var nSamples: CUint,
    public var clockid: KernelClockidT,
    public var rsv: UIntArray,
    public var ts: List<List<PtpClockTime>>,
) {
    public open fun clone(): PtpSysOffsetExtended = PtpSysOffsetExtended(nSamples, clockid, rsv, ts)

    override fun toString(): String = "PtpSysOffsetExtended(nSamples=$nSamples, clockid=$clockid, rsv=$rsv, ts=$ts)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtpSysOffsetExtended> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtpSysOffsetExtended",
                    fields =
                        listOf(
                            FieldSpec("nSamples", 4L, 4L),
                            FieldSpec("clockid", 4L, 4L),
                            FieldSpec("rsv", 8L, 4L),
                            FieldSpec("ts", ((PTP_MAX_SAMPLES.toInt()).toLong() * (fixedListTypeLayout(PtpClockTime.typeLayout(), 3)).strideBytes), 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtpSysOffsetExtended(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uIntArray(2)).readNative(addr + 8L),
                        (fixedListTypeLayout(fixedListTypeLayout(PtpClockTime.typeLayout(), 3), PTP_MAX_SAMPLES.toInt())).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.nSamples)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.clockid)
                    (PrimitiveArrayLayouts.uIntArray(2)).writeNative(addr + 8L, value.rsv)
                    (fixedListTypeLayout(fixedListTypeLayout(PtpClockTime.typeLayout(), 3), PTP_MAX_SAMPLES.toInt())).writeNative(addr + 16L, value.ts)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtpSysOffsetExtended> = TYPE_LAYOUT
    }
}

public open class PtpSysOffsetPrecise(
    public var device: PtpClockTime,
    public var sysRealtime: PtpClockTime,
    public var sysMonoraw: PtpClockTime,
    public var rsv: UIntArray,
) {
    public open fun clone(): PtpSysOffsetPrecise = PtpSysOffsetPrecise(device, sysRealtime, sysMonoraw, rsv)

    override fun toString(): String = "PtpSysOffsetPrecise(device=$device, sysRealtime=$sysRealtime, sysMonoraw=$sysMonoraw, rsv=$rsv)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtpSysOffsetPrecise> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtpSysOffsetPrecise",
                    fields =
                        listOf(
                            FieldSpec("device", 16L, 8L),
                            FieldSpec("sysRealtime", 16L, 8L),
                            FieldSpec("sysMonoraw", 16L, 8L),
                            FieldSpec("rsv", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtpSysOffsetPrecise(
                        (PtpClockTime.typeLayout()).readNative(addr),
                        (PtpClockTime.typeLayout()).readNative(addr + 16L),
                        (PtpClockTime.typeLayout()).readNative(addr + 32L),
                        (PrimitiveArrayLayouts.uIntArray(4)).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (PtpClockTime.typeLayout()).writeNative(addr, value.device)
                    (PtpClockTime.typeLayout()).writeNative(addr + 16L, value.sysRealtime)
                    (PtpClockTime.typeLayout()).writeNative(addr + 32L, value.sysMonoraw)
                    (PrimitiveArrayLayouts.uIntArray(4)).writeNative(addr + 48L, value.rsv)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtpSysOffsetPrecise> = TYPE_LAYOUT
    }
}

public open class PtpExttsEvent(
    public var t: PtpClockTime,
    public var index: CUint,
    public var flags: CUint,
    public var rsv: UIntArray,
) {
    public open fun clone(): PtpExttsEvent = PtpExttsEvent(t, index, flags, rsv)

    override fun toString(): String = "PtpExttsEvent(t=$t, index=$index, flags=$flags, rsv=$rsv)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtpExttsEvent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtpExttsEvent",
                    fields =
                        listOf(
                            FieldSpec("t", 16L, 8L),
                            FieldSpec("index", 4L, 4L),
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("rsv", 8L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtpExttsEvent(
                        (PtpClockTime.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveArrayLayouts.uIntArray(2)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PtpClockTime.typeLayout()).writeNative(addr, value.t)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.index)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.flags)
                    (PrimitiveArrayLayouts.uIntArray(2)).writeNative(addr + 24L, value.rsv)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtpExttsEvent> = TYPE_LAYOUT
    }
}

// linux/sctp.h
public open class SctpInitmsg(
    public var sinitNumOstreams: U16,
    public var sinitMaxInstreams: U16,
    public var sinitMaxAttempts: U16,
    public var sinitMaxInitTimeo: U16,
) {
    public open fun clone(): SctpInitmsg = SctpInitmsg(sinitNumOstreams, sinitMaxInstreams, sinitMaxAttempts, sinitMaxInitTimeo)

    override fun toString(): String = "SctpInitmsg(sinitNumOstreams=$sinitNumOstreams, sinitMaxInstreams=$sinitMaxInstreams, sinitMaxAttempts=$sinitMaxAttempts, sinitMaxInitTimeo=$sinitMaxInitTimeo)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpInitmsg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpInitmsg",
                    fields =
                        listOf(
                            FieldSpec("sinitNumOstreams", 2L, 2L),
                            FieldSpec("sinitMaxInstreams", 2L, 2L),
                            FieldSpec("sinitMaxAttempts", 2L, 2L),
                            FieldSpec("sinitMaxInitTimeo", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpInitmsg(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sinitNumOstreams)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sinitMaxInstreams)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.sinitMaxAttempts)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.sinitMaxInitTimeo)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpInitmsg> = TYPE_LAYOUT
    }
}

public open class SctpSndrcvinfo(
    public var sinfoStream: U16,
    public var sinfoSsn: U16,
    public var sinfoFlags: U16,
    public var sinfoPpid: U32,
    public var sinfoContext: U32,
    public var sinfoTimetolive: U32,
    public var sinfoTsn: U32,
    public var sinfoCumtsn: U32,
    public var sinfoAssocId: SctpAssocT,
) {
    public open fun clone(): SctpSndrcvinfo = SctpSndrcvinfo(sinfoStream, sinfoSsn, sinfoFlags, sinfoPpid, sinfoContext, sinfoTimetolive, sinfoTsn, sinfoCumtsn, sinfoAssocId)

    override fun toString(): String = "SctpSndrcvinfo(sinfoStream=$sinfoStream, sinfoSsn=$sinfoSsn, sinfoFlags=$sinfoFlags, sinfoPpid=$sinfoPpid, sinfoContext=$sinfoContext, sinfoTimetolive=$sinfoTimetolive, sinfoTsn=$sinfoTsn, sinfoCumtsn=$sinfoCumtsn, sinfoAssocId=$sinfoAssocId)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpSndrcvinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpSndrcvinfo",
                    fields =
                        listOf(
                            FieldSpec("sinfoStream", 2L, 2L),
                            FieldSpec("sinfoSsn", 2L, 2L),
                            FieldSpec("sinfoFlags", 2L, 2L),
                            FieldSpec("sinfoPpid", 4L, 4L),
                            FieldSpec("sinfoContext", 4L, 4L),
                            FieldSpec("sinfoTimetolive", 4L, 4L),
                            FieldSpec("sinfoTsn", 4L, 4L),
                            FieldSpec("sinfoCumtsn", 4L, 4L),
                            FieldSpec("sinfoAssocId", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpSndrcvinfo(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sinfoStream)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sinfoSsn)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.sinfoFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.sinfoPpid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.sinfoContext)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.sinfoTimetolive)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.sinfoTsn)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.sinfoCumtsn)
                    (PrimitiveLayouts.I32).writeNative(addr + 28L, value.sinfoAssocId)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpSndrcvinfo> = TYPE_LAYOUT
    }
}

public open class SctpSndinfo(
    public var sndSid: U16,
    public var sndFlags: U16,
    public var sndPpid: U32,
    public var sndContext: U32,
    public var sndAssocId: SctpAssocT,
) {
    public open fun clone(): SctpSndinfo = SctpSndinfo(sndSid, sndFlags, sndPpid, sndContext, sndAssocId)

    override fun toString(): String = "SctpSndinfo(sndSid=$sndSid, sndFlags=$sndFlags, sndPpid=$sndPpid, sndContext=$sndContext, sndAssocId=$sndAssocId)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpSndinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpSndinfo",
                    fields =
                        listOf(
                            FieldSpec("sndSid", 2L, 2L),
                            FieldSpec("sndFlags", 2L, 2L),
                            FieldSpec("sndPpid", 4L, 4L),
                            FieldSpec("sndContext", 4L, 4L),
                            FieldSpec("sndAssocId", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpSndinfo(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sndSid)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sndFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.sndPpid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.sndContext)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.sndAssocId)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpSndinfo> = TYPE_LAYOUT
    }
}

public open class SctpRcvinfo(
    public var rcvSid: U16,
    public var rcvSsn: U16,
    public var rcvFlags: U16,
    public var rcvPpid: U32,
    public var rcvTsn: U32,
    public var rcvCumtsn: U32,
    public var rcvContext: U32,
    public var rcvAssocId: SctpAssocT,
) {
    public open fun clone(): SctpRcvinfo = SctpRcvinfo(rcvSid, rcvSsn, rcvFlags, rcvPpid, rcvTsn, rcvCumtsn, rcvContext, rcvAssocId)

    override fun toString(): String = "SctpRcvinfo(rcvSid=$rcvSid, rcvSsn=$rcvSsn, rcvFlags=$rcvFlags, rcvPpid=$rcvPpid, rcvTsn=$rcvTsn, rcvCumtsn=$rcvCumtsn, rcvContext=$rcvContext, rcvAssocId=$rcvAssocId)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpRcvinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpRcvinfo",
                    fields =
                        listOf(
                            FieldSpec("rcvSid", 2L, 2L),
                            FieldSpec("rcvSsn", 2L, 2L),
                            FieldSpec("rcvFlags", 2L, 2L),
                            FieldSpec("rcvPpid", 4L, 4L),
                            FieldSpec("rcvTsn", 4L, 4L),
                            FieldSpec("rcvCumtsn", 4L, 4L),
                            FieldSpec("rcvContext", 4L, 4L),
                            FieldSpec("rcvAssocId", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpRcvinfo(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.rcvSid)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.rcvSsn)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.rcvFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.rcvPpid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.rcvTsn)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.rcvCumtsn)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.rcvContext)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.rcvAssocId)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpRcvinfo> = TYPE_LAYOUT
    }
}

public open class SctpNxtinfo(
    public var nxtSid: U16,
    public var nxtFlags: U16,
    public var nxtPpid: U32,
    public var nxtLength: U32,
    public var nxtAssocId: SctpAssocT,
) {
    public open fun clone(): SctpNxtinfo = SctpNxtinfo(nxtSid, nxtFlags, nxtPpid, nxtLength, nxtAssocId)

    override fun toString(): String = "SctpNxtinfo(nxtSid=$nxtSid, nxtFlags=$nxtFlags, nxtPpid=$nxtPpid, nxtLength=$nxtLength, nxtAssocId=$nxtAssocId)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpNxtinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpNxtinfo",
                    fields =
                        listOf(
                            FieldSpec("nxtSid", 2L, 2L),
                            FieldSpec("nxtFlags", 2L, 2L),
                            FieldSpec("nxtPpid", 4L, 4L),
                            FieldSpec("nxtLength", 4L, 4L),
                            FieldSpec("nxtAssocId", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpNxtinfo(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.nxtSid)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.nxtFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.nxtPpid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.nxtLength)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.nxtAssocId)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpNxtinfo> = TYPE_LAYOUT
    }
}

public open class SctpPrinfo(
    public var prPolicy: U16,
    public var prValue: U32,
) {
    public open fun clone(): SctpPrinfo = SctpPrinfo(prPolicy, prValue)

    override fun toString(): String = "SctpPrinfo(prPolicy=$prPolicy, prValue=$prValue)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpPrinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpPrinfo",
                    fields =
                        listOf(
                            FieldSpec("prPolicy", 2L, 2L),
                            FieldSpec("prValue", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpPrinfo(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.prPolicy)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.prValue)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpPrinfo> = TYPE_LAYOUT
    }
}

public open class SctpAuthinfo(
    public var authKeynumber: U16,
) {
    public open fun clone(): SctpAuthinfo = SctpAuthinfo(authKeynumber)

    override fun toString(): String = "SctpAuthinfo(authKeynumber=$authKeynumber)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpAuthinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpAuthinfo",
                    fields =
                        listOf(
                            FieldSpec("authKeynumber", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpAuthinfo(
                        (PrimitiveLayouts.U16).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.authKeynumber)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpAuthinfo> = TYPE_LAYOUT
    }
}

// linux/tls.h
public open class TlsCryptoInfo(
    public var version: U16,
    public var cipherType: U16,
) {
    public open fun clone(): TlsCryptoInfo = TlsCryptoInfo(version, cipherType)

    override fun toString(): String = "TlsCryptoInfo(version=$version, cipherType=$cipherType)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TlsCryptoInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TlsCryptoInfo",
                    fields =
                        listOf(
                            FieldSpec("version", 2L, 2L),
                            FieldSpec("cipherType", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    TlsCryptoInfo(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.version)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.cipherType)
                },
            )

        public fun typeLayout(): StructTypeLayout<TlsCryptoInfo> = TYPE_LAYOUT
    }
}

public open class Tls12CryptoInfoAesGcm128(
    public var info: TlsCryptoInfo,
    public var iv: UByteArray,
    public var key: UByteArray,
    public var salt: UByteArray,
    public var recSeq: UByteArray,
) {
    public open fun clone(): Tls12CryptoInfoAesGcm128 = Tls12CryptoInfoAesGcm128(info, iv, key, salt, recSeq)

    override fun toString(): String = "Tls12CryptoInfoAesGcm128(info=$info, iv=$iv, key=$key, salt=$salt, recSeq=$recSeq)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Tls12CryptoInfoAesGcm128> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Tls12CryptoInfoAesGcm128",
                    fields =
                        listOf(
                            FieldSpec("info", 4L, 2L),
                            FieldSpec("iv", ((TLS_CIPHER_AES_GCM_128_IV_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("key", ((TLS_CIPHER_AES_GCM_128_KEY_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("salt", ((TLS_CIPHER_AES_GCM_128_SALT_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("recSeq", ((TLS_CIPHER_AES_GCM_128_REC_SEQ_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Tls12CryptoInfoAesGcm128(
                        (TlsCryptoInfo.typeLayout()).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_GCM_128_IV_SIZE)).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_GCM_128_KEY_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("key")),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_GCM_128_SALT_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("salt")),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_GCM_128_REC_SEQ_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("recSeq")),
                    )
                },
                { addr, value ->
                    (TlsCryptoInfo.typeLayout()).writeNative(addr, value.info)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_GCM_128_IV_SIZE)).writeNative(addr + 4L, value.iv)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_GCM_128_KEY_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("key"), value.key)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_GCM_128_SALT_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("salt"), value.salt)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_GCM_128_REC_SEQ_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("recSeq"), value.recSeq)
                },
            )

        public fun typeLayout(): StructTypeLayout<Tls12CryptoInfoAesGcm128> = TYPE_LAYOUT
    }
}

public open class Tls12CryptoInfoAesGcm256(
    public var info: TlsCryptoInfo,
    public var iv: UByteArray,
    public var key: UByteArray,
    public var salt: UByteArray,
    public var recSeq: UByteArray,
) {
    public open fun clone(): Tls12CryptoInfoAesGcm256 = Tls12CryptoInfoAesGcm256(info, iv, key, salt, recSeq)

    override fun toString(): String = "Tls12CryptoInfoAesGcm256(info=$info, iv=$iv, key=$key, salt=$salt, recSeq=$recSeq)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Tls12CryptoInfoAesGcm256> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Tls12CryptoInfoAesGcm256",
                    fields =
                        listOf(
                            FieldSpec("info", 4L, 2L),
                            FieldSpec("iv", ((TLS_CIPHER_AES_GCM_256_IV_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("key", ((TLS_CIPHER_AES_GCM_256_KEY_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("salt", ((TLS_CIPHER_AES_GCM_256_SALT_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("recSeq", ((TLS_CIPHER_AES_GCM_256_REC_SEQ_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Tls12CryptoInfoAesGcm256(
                        (TlsCryptoInfo.typeLayout()).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_GCM_256_IV_SIZE)).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_GCM_256_KEY_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("key")),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_GCM_256_SALT_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("salt")),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_GCM_256_REC_SEQ_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("recSeq")),
                    )
                },
                { addr, value ->
                    (TlsCryptoInfo.typeLayout()).writeNative(addr, value.info)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_GCM_256_IV_SIZE)).writeNative(addr + 4L, value.iv)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_GCM_256_KEY_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("key"), value.key)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_GCM_256_SALT_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("salt"), value.salt)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_GCM_256_REC_SEQ_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("recSeq"), value.recSeq)
                },
            )

        public fun typeLayout(): StructTypeLayout<Tls12CryptoInfoAesGcm256> = TYPE_LAYOUT
    }
}

public open class Tls12CryptoInfoAesCcm128(
    public var info: TlsCryptoInfo,
    public var iv: UByteArray,
    public var key: UByteArray,
    public var salt: UByteArray,
    public var recSeq: UByteArray,
) {
    public open fun clone(): Tls12CryptoInfoAesCcm128 = Tls12CryptoInfoAesCcm128(info, iv, key, salt, recSeq)

    override fun toString(): String = "Tls12CryptoInfoAesCcm128(info=$info, iv=$iv, key=$key, salt=$salt, recSeq=$recSeq)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Tls12CryptoInfoAesCcm128> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Tls12CryptoInfoAesCcm128",
                    fields =
                        listOf(
                            FieldSpec("info", 4L, 2L),
                            FieldSpec("iv", ((TLS_CIPHER_AES_CCM_128_IV_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("key", ((TLS_CIPHER_AES_CCM_128_KEY_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("salt", ((TLS_CIPHER_AES_CCM_128_SALT_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("recSeq", ((TLS_CIPHER_AES_CCM_128_REC_SEQ_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Tls12CryptoInfoAesCcm128(
                        (TlsCryptoInfo.typeLayout()).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_CCM_128_IV_SIZE)).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_CCM_128_KEY_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("key")),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_CCM_128_SALT_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("salt")),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_CCM_128_REC_SEQ_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("recSeq")),
                    )
                },
                { addr, value ->
                    (TlsCryptoInfo.typeLayout()).writeNative(addr, value.info)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_CCM_128_IV_SIZE)).writeNative(addr + 4L, value.iv)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_CCM_128_KEY_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("key"), value.key)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_CCM_128_SALT_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("salt"), value.salt)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_AES_CCM_128_REC_SEQ_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("recSeq"), value.recSeq)
                },
            )

        public fun typeLayout(): StructTypeLayout<Tls12CryptoInfoAesCcm128> = TYPE_LAYOUT
    }
}

public open class Tls12CryptoInfoChacha20Poly1305(
    public var info: TlsCryptoInfo,
    public var iv: UByteArray,
    public var key: UByteArray,
    public var salt: UByteArray,
    public var recSeq: UByteArray,
) {
    public open fun clone(): Tls12CryptoInfoChacha20Poly1305 = Tls12CryptoInfoChacha20Poly1305(info, iv, key, salt, recSeq)

    override fun toString(): String = "Tls12CryptoInfoChacha20Poly1305(info=$info, iv=$iv, key=$key, salt=$salt, recSeq=$recSeq)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Tls12CryptoInfoChacha20Poly1305> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Tls12CryptoInfoChacha20Poly1305",
                    fields =
                        listOf(
                            FieldSpec("info", 4L, 2L),
                            FieldSpec("iv", ((TLS_CIPHER_CHACHA20_POLY1305_IV_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("key", ((TLS_CIPHER_CHACHA20_POLY1305_KEY_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("salt", ((TLS_CIPHER_CHACHA20_POLY1305_SALT_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("recSeq", ((TLS_CIPHER_CHACHA20_POLY1305_REC_SEQ_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Tls12CryptoInfoChacha20Poly1305(
                        (TlsCryptoInfo.typeLayout()).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_CHACHA20_POLY1305_IV_SIZE)).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_CHACHA20_POLY1305_KEY_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("key")),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_CHACHA20_POLY1305_SALT_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("salt")),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_CHACHA20_POLY1305_REC_SEQ_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("recSeq")),
                    )
                },
                { addr, value ->
                    (TlsCryptoInfo.typeLayout()).writeNative(addr, value.info)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_CHACHA20_POLY1305_IV_SIZE)).writeNative(addr + 4L, value.iv)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_CHACHA20_POLY1305_KEY_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("key"), value.key)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_CHACHA20_POLY1305_SALT_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("salt"), value.salt)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_CHACHA20_POLY1305_REC_SEQ_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("recSeq"), value.recSeq)
                },
            )

        public fun typeLayout(): StructTypeLayout<Tls12CryptoInfoChacha20Poly1305> = TYPE_LAYOUT
    }
}

public open class Tls12CryptoInfoSm4Gcm(
    public var info: TlsCryptoInfo,
    public var iv: UByteArray,
    public var key: UByteArray,
    public var salt: UByteArray,
    public var recSeq: UByteArray,
) {
    public open fun clone(): Tls12CryptoInfoSm4Gcm = Tls12CryptoInfoSm4Gcm(info, iv, key, salt, recSeq)

    override fun toString(): String = "Tls12CryptoInfoSm4Gcm(info=$info, iv=$iv, key=$key, salt=$salt, recSeq=$recSeq)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Tls12CryptoInfoSm4Gcm> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Tls12CryptoInfoSm4Gcm",
                    fields =
                        listOf(
                            FieldSpec("info", 4L, 2L),
                            FieldSpec("iv", ((TLS_CIPHER_SM4_GCM_IV_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("key", ((TLS_CIPHER_SM4_GCM_KEY_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("salt", ((TLS_CIPHER_SM4_GCM_SALT_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("recSeq", ((TLS_CIPHER_SM4_GCM_REC_SEQ_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Tls12CryptoInfoSm4Gcm(
                        (TlsCryptoInfo.typeLayout()).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_SM4_GCM_IV_SIZE)).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_SM4_GCM_KEY_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("key")),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_SM4_GCM_SALT_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("salt")),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_SM4_GCM_REC_SEQ_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("recSeq")),
                    )
                },
                { addr, value ->
                    (TlsCryptoInfo.typeLayout()).writeNative(addr, value.info)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_SM4_GCM_IV_SIZE)).writeNative(addr + 4L, value.iv)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_SM4_GCM_KEY_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("key"), value.key)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_SM4_GCM_SALT_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("salt"), value.salt)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_SM4_GCM_REC_SEQ_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("recSeq"), value.recSeq)
                },
            )

        public fun typeLayout(): StructTypeLayout<Tls12CryptoInfoSm4Gcm> = TYPE_LAYOUT
    }
}

public open class Tls12CryptoInfoSm4Ccm(
    public var info: TlsCryptoInfo,
    public var iv: UByteArray,
    public var key: UByteArray,
    public var salt: UByteArray,
    public var recSeq: UByteArray,
) {
    public open fun clone(): Tls12CryptoInfoSm4Ccm = Tls12CryptoInfoSm4Ccm(info, iv, key, salt, recSeq)

    override fun toString(): String = "Tls12CryptoInfoSm4Ccm(info=$info, iv=$iv, key=$key, salt=$salt, recSeq=$recSeq)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Tls12CryptoInfoSm4Ccm> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Tls12CryptoInfoSm4Ccm",
                    fields =
                        listOf(
                            FieldSpec("info", 4L, 2L),
                            FieldSpec("iv", ((TLS_CIPHER_SM4_CCM_IV_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("key", ((TLS_CIPHER_SM4_CCM_KEY_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("salt", ((TLS_CIPHER_SM4_CCM_SALT_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("recSeq", ((TLS_CIPHER_SM4_CCM_REC_SEQ_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Tls12CryptoInfoSm4Ccm(
                        (TlsCryptoInfo.typeLayout()).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_SM4_CCM_IV_SIZE)).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_SM4_CCM_KEY_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("key")),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_SM4_CCM_SALT_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("salt")),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_SM4_CCM_REC_SEQ_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("recSeq")),
                    )
                },
                { addr, value ->
                    (TlsCryptoInfo.typeLayout()).writeNative(addr, value.info)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_SM4_CCM_IV_SIZE)).writeNative(addr + 4L, value.iv)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_SM4_CCM_KEY_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("key"), value.key)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_SM4_CCM_SALT_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("salt"), value.salt)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_SM4_CCM_REC_SEQ_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("recSeq"), value.recSeq)
                },
            )

        public fun typeLayout(): StructTypeLayout<Tls12CryptoInfoSm4Ccm> = TYPE_LAYOUT
    }
}

public open class Tls12CryptoInfoAriaGcm128(
    public var info: TlsCryptoInfo,
    public var iv: UByteArray,
    public var key: UByteArray,
    public var salt: UByteArray,
    public var recSeq: UByteArray,
) {
    public open fun clone(): Tls12CryptoInfoAriaGcm128 = Tls12CryptoInfoAriaGcm128(info, iv, key, salt, recSeq)

    override fun toString(): String = "Tls12CryptoInfoAriaGcm128(info=$info, iv=$iv, key=$key, salt=$salt, recSeq=$recSeq)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Tls12CryptoInfoAriaGcm128> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Tls12CryptoInfoAriaGcm128",
                    fields =
                        listOf(
                            FieldSpec("info", 4L, 2L),
                            FieldSpec("iv", ((TLS_CIPHER_ARIA_GCM_128_IV_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("key", ((TLS_CIPHER_ARIA_GCM_128_KEY_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("salt", ((TLS_CIPHER_ARIA_GCM_128_SALT_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("recSeq", ((TLS_CIPHER_ARIA_GCM_128_REC_SEQ_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Tls12CryptoInfoAriaGcm128(
                        (TlsCryptoInfo.typeLayout()).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_ARIA_GCM_128_IV_SIZE)).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_ARIA_GCM_128_KEY_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("key")),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_ARIA_GCM_128_SALT_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("salt")),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_ARIA_GCM_128_REC_SEQ_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("recSeq")),
                    )
                },
                { addr, value ->
                    (TlsCryptoInfo.typeLayout()).writeNative(addr, value.info)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_ARIA_GCM_128_IV_SIZE)).writeNative(addr + 4L, value.iv)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_ARIA_GCM_128_KEY_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("key"), value.key)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_ARIA_GCM_128_SALT_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("salt"), value.salt)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_ARIA_GCM_128_REC_SEQ_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("recSeq"), value.recSeq)
                },
            )

        public fun typeLayout(): StructTypeLayout<Tls12CryptoInfoAriaGcm128> = TYPE_LAYOUT
    }
}

public open class Tls12CryptoInfoAriaGcm256(
    public var info: TlsCryptoInfo,
    public var iv: UByteArray,
    public var key: UByteArray,
    public var salt: UByteArray,
    public var recSeq: UByteArray,
) {
    public open fun clone(): Tls12CryptoInfoAriaGcm256 = Tls12CryptoInfoAriaGcm256(info, iv, key, salt, recSeq)

    override fun toString(): String = "Tls12CryptoInfoAriaGcm256(info=$info, iv=$iv, key=$key, salt=$salt, recSeq=$recSeq)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Tls12CryptoInfoAriaGcm256> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Tls12CryptoInfoAriaGcm256",
                    fields =
                        listOf(
                            FieldSpec("info", 4L, 2L),
                            FieldSpec("iv", ((TLS_CIPHER_ARIA_GCM_256_IV_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("key", ((TLS_CIPHER_ARIA_GCM_256_KEY_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("salt", ((TLS_CIPHER_ARIA_GCM_256_SALT_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("recSeq", ((TLS_CIPHER_ARIA_GCM_256_REC_SEQ_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Tls12CryptoInfoAriaGcm256(
                        (TlsCryptoInfo.typeLayout()).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_ARIA_GCM_256_IV_SIZE)).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_ARIA_GCM_256_KEY_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("key")),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_ARIA_GCM_256_SALT_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("salt")),
                        (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_ARIA_GCM_256_REC_SEQ_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("recSeq")),
                    )
                },
                { addr, value ->
                    (TlsCryptoInfo.typeLayout()).writeNative(addr, value.info)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_ARIA_GCM_256_IV_SIZE)).writeNative(addr + 4L, value.iv)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_ARIA_GCM_256_KEY_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("key"), value.key)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_ARIA_GCM_256_SALT_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("salt"), value.salt)
                    (PrimitiveArrayLayouts.uByteArray(TLS_CIPHER_ARIA_GCM_256_REC_SEQ_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("recSeq"), value.recSeq)
                },
            )

        public fun typeLayout(): StructTypeLayout<Tls12CryptoInfoAriaGcm256> = TYPE_LAYOUT
    }
}

// linux/wireless.h
public open class IwParam(
    public var value: S32,
    public var fixed: U8,
    public var disabled: U8,
    public var flags: U16,
) {
    public open fun clone(): IwParam = IwParam(value, fixed, disabled, flags)

    override fun toString(): String = "IwParam(value=$value, fixed=$fixed, disabled=$disabled, flags=$flags)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IwParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IwParam",
                    fields =
                        listOf(
                            FieldSpec("value", 4L, 4L),
                            FieldSpec("fixed", 1L, 1L),
                            FieldSpec("disabled", 1L, 1L),
                            FieldSpec("flags", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IwParam(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 4L),
                        (PrimitiveLayouts.U8).readNative(addr + 5L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.value)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.fixed)
                    (PrimitiveLayouts.U8).writeNative(addr + 5L, value.disabled)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.flags)
                },
            )

        public fun typeLayout(): StructTypeLayout<IwParam> = TYPE_LAYOUT
    }
}

public open class IwPoint internal constructor(
    pointerCtorArg: MutPtr,
    public var length: U16,
    public var flags: U16,
) {
    public var pointer: MutPtr = pointerCtorArg
        internal set

    public open fun clone(): IwPoint = IwPoint(pointer, length, flags)

    override fun toString(): String = "IwPoint(pointer=$pointer, length=$length, flags=$flags)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IwPoint> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IwPoint",
                    fields =
                        listOf(
                            FieldSpec("pointer", 8L, 8L),
                            FieldSpec("length", 2L, 2L),
                            FieldSpec("flags", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IwPoint(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 8L),
                        (PrimitiveLayouts.U16).readNative(addr + 10L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.pointer)
                    (PrimitiveLayouts.U16).writeNative(addr + 8L, value.length)
                    (PrimitiveLayouts.U16).writeNative(addr + 10L, value.flags)
                },
            )

        public fun typeLayout(): StructTypeLayout<IwPoint> = TYPE_LAYOUT

        public operator fun invoke(
            pointer: MutPtr,
            length: U16,
            flags: U16,
        ): IwPoint =
            IwPoint(
                pointerCtorArg = pointer,
                length = length,
                flags = flags,
            )
    }
}

public open class IwFreq(
    public var m: S32,
    public var e: S16,
    public var i: U8,
    public var flags: U8,
) {
    public open fun clone(): IwFreq = IwFreq(m, e, i, flags)

    override fun toString(): String = "IwFreq(m=$m, e=$e, i=$i, flags=$flags)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IwFreq> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IwFreq",
                    fields =
                        listOf(
                            FieldSpec("m", 4L, 4L),
                            FieldSpec("e", 2L, 2L),
                            FieldSpec("i", 1L, 1L),
                            FieldSpec("flags", 1L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IwFreq(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 4L),
                        (PrimitiveLayouts.U8).readNative(addr + 6L),
                        (PrimitiveLayouts.U8).readNative(addr + 7L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.m)
                    (PrimitiveLayouts.I16).writeNative(addr + 4L, value.e)
                    (PrimitiveLayouts.U8).writeNative(addr + 6L, value.i)
                    (PrimitiveLayouts.U8).writeNative(addr + 7L, value.flags)
                },
            )

        public fun typeLayout(): StructTypeLayout<IwFreq> = TYPE_LAYOUT
    }
}

public open class IwQuality(
    public var qual: U8,
    public var level: U8,
    public var noise: U8,
    public var updated: U8,
) {
    public open fun clone(): IwQuality = IwQuality(qual, level, noise, updated)

    override fun toString(): String = "IwQuality(qual=$qual, level=$level, noise=$noise, updated=$updated)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IwQuality> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IwQuality",
                    fields =
                        listOf(
                            FieldSpec("qual", 1L, 1L),
                            FieldSpec("level", 1L, 1L),
                            FieldSpec("noise", 1L, 1L),
                            FieldSpec("updated", 1L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IwQuality(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U8).readNative(addr + 2L),
                        (PrimitiveLayouts.U8).readNative(addr + 3L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.qual)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.level)
                    (PrimitiveLayouts.U8).writeNative(addr + 2L, value.noise)
                    (PrimitiveLayouts.U8).writeNative(addr + 3L, value.updated)
                },
            )

        public fun typeLayout(): StructTypeLayout<IwQuality> = TYPE_LAYOUT
    }
}

public open class IwDiscarded(
    public var nwid: U32,
    public var code: U32,
    public var fragment: U32,
    public var retries: U32,
    public var pubmisc: U32,
) {
    public open fun clone(): IwDiscarded = IwDiscarded(nwid, code, fragment, retries, pubmisc)

    override fun toString(): String = "IwDiscarded(nwid=$nwid, code=$code, fragment=$fragment, retries=$retries, pubmisc=$pubmisc)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IwDiscarded> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IwDiscarded",
                    fields =
                        listOf(
                            FieldSpec("nwid", 4L, 4L),
                            FieldSpec("code", 4L, 4L),
                            FieldSpec("fragment", 4L, 4L),
                            FieldSpec("retries", 4L, 4L),
                            FieldSpec("pubmisc", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IwDiscarded(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.nwid)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.code)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.fragment)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.retries)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.pubmisc)
                },
            )

        public fun typeLayout(): StructTypeLayout<IwDiscarded> = TYPE_LAYOUT
    }
}

public open class IwMissed(
    public var beacon: U32,
) {
    public open fun clone(): IwMissed = IwMissed(beacon)

    override fun toString(): String = "IwMissed(beacon=$beacon)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IwMissed> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IwMissed",
                    fields =
                        listOf(
                            FieldSpec("beacon", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IwMissed(
                        (PrimitiveLayouts.U32).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.beacon)
                },
            )

        public fun typeLayout(): StructTypeLayout<IwMissed> = TYPE_LAYOUT
    }
}

public open class IwScanReq(
    public var scanType: U8,
    public var essidLen: U8,
    public var numChannels: U8,
    public var flags: U8,
    public var bssid: Sockaddr,
    public var essid: UByteArray,
    public var minChannelTime: U32,
    public var maxChannelTime: U32,
    public var channelList: List<IwFreq>,
) {
    public open fun clone(): IwScanReq = IwScanReq(scanType, essidLen, numChannels, flags, bssid, essid, minChannelTime, maxChannelTime, channelList)

    override fun toString(): String = "IwScanReq(scanType=$scanType, essidLen=$essidLen, numChannels=$numChannels, flags=$flags, bssid=$bssid, essid=$essid, minChannelTime=$minChannelTime, maxChannelTime=$maxChannelTime, channelList=$channelList)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IwScanReq> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IwScanReq",
                    fields =
                        listOf(
                            FieldSpec("scanType", 1L, 1L),
                            FieldSpec("essidLen", 1L, 1L),
                            FieldSpec("numChannels", 1L, 1L),
                            FieldSpec("flags", 1L, 1L),
                            FieldSpec("bssid", Sockaddr.typeLayout().sizeBytes, Sockaddr.typeLayout().alignBytes),
                            FieldSpec("essid", ((IW_ESSID_MAX_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("minChannelTime", 4L, 4L),
                            FieldSpec("maxChannelTime", 4L, 4L),
                            FieldSpec("channelList", ((IW_MAX_FREQUENCIES).toLong() * (IwFreq.typeLayout()).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IwScanReq(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U8).readNative(addr + 2L),
                        (PrimitiveLayouts.U8).readNative(addr + 3L),
                        (Sockaddr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bssid")),
                        (PrimitiveArrayLayouts.uByteArray(IW_ESSID_MAX_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("essid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("minChannelTime")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxChannelTime")),
                        (fixedListTypeLayout(IwFreq.typeLayout(), IW_MAX_FREQUENCIES)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("channelList")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.scanType)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.essidLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 2L, value.numChannels)
                    (PrimitiveLayouts.U8).writeNative(addr + 3L, value.flags)
                    (Sockaddr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bssid"), value.bssid)
                    (PrimitiveArrayLayouts.uByteArray(IW_ESSID_MAX_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("essid"), value.essid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("minChannelTime"), value.minChannelTime)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxChannelTime"), value.maxChannelTime)
                    (fixedListTypeLayout(IwFreq.typeLayout(), IW_MAX_FREQUENCIES)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("channelList"), value.channelList)
                },
            )

        public fun typeLayout(): StructTypeLayout<IwScanReq> = TYPE_LAYOUT
    }
}

public open class IwEncodeExt(
    public var extFlags: U32,
    public var txSeq: UByteArray,
    public var rxSeq: UByteArray,
    public var addr: Sockaddr,
    public var alg: U16,
    public var keyLen: U16,
    public var key: UByteArray,
) {
    public open fun clone(): IwEncodeExt = IwEncodeExt(extFlags, txSeq, rxSeq, addr, alg, keyLen, key)

    override fun toString(): String = "IwEncodeExt(extFlags=$extFlags, txSeq=$txSeq, rxSeq=$rxSeq, addr=$addr, alg=$alg, keyLen=$keyLen, key=$key)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IwEncodeExt> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IwEncodeExt",
                    fields =
                        listOf(
                            FieldSpec("extFlags", 4L, 4L),
                            FieldSpec("txSeq", ((IW_ENCODE_SEQ_MAX_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("rxSeq", ((IW_ENCODE_SEQ_MAX_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("addr", Sockaddr.typeLayout().sizeBytes, Sockaddr.typeLayout().alignBytes),
                            FieldSpec("alg", 2L, 2L),
                            FieldSpec("keyLen", 2L, 2L),
                            FieldSpec("key", 0L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IwEncodeExt(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(IW_ENCODE_SEQ_MAX_SIZE)).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uByteArray(IW_ENCODE_SEQ_MAX_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rxSeq")),
                        (Sockaddr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("addr")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("alg")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("keyLen")),
                        (PrimitiveArrayLayouts.uByteArray(0)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("key")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.extFlags)
                    (PrimitiveArrayLayouts.uByteArray(IW_ENCODE_SEQ_MAX_SIZE)).writeNative(addr + 4L, value.txSeq)
                    (PrimitiveArrayLayouts.uByteArray(IW_ENCODE_SEQ_MAX_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rxSeq"), value.rxSeq)
                    (Sockaddr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("addr"), value.addr)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("alg"), value.alg)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("keyLen"), value.keyLen)
                    (PrimitiveArrayLayouts.uByteArray(0)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("key"), value.key)
                },
            )

        public fun typeLayout(): StructTypeLayout<IwEncodeExt> = TYPE_LAYOUT
    }
}

public open class IwPmksa(
    public var cmd: U32,
    public var bssid: Sockaddr,
    public var pmkid: UByteArray,
) {
    public open fun clone(): IwPmksa = IwPmksa(cmd, bssid, pmkid)

    override fun toString(): String = "IwPmksa(cmd=$cmd, bssid=$bssid, pmkid=$pmkid)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IwPmksa> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IwPmksa",
                    fields =
                        listOf(
                            FieldSpec("cmd", 4L, 4L),
                            FieldSpec("bssid", Sockaddr.typeLayout().sizeBytes, Sockaddr.typeLayout().alignBytes),
                            FieldSpec("pmkid", ((IW_PMKID_LEN).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IwPmksa(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (Sockaddr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bssid")),
                        (PrimitiveArrayLayouts.uByteArray(IW_PMKID_LEN)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pmkid")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cmd)
                    (Sockaddr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bssid"), value.bssid)
                    (PrimitiveArrayLayouts.uByteArray(IW_PMKID_LEN)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pmkid"), value.pmkid)
                },
            )

        public fun typeLayout(): StructTypeLayout<IwPmksa> = TYPE_LAYOUT
    }
}

public open class IwPmkidCand(
    public var flags: U32,
    public var index: U32,
    public var bssid: Sockaddr,
) {
    public open fun clone(): IwPmkidCand = IwPmkidCand(flags, index, bssid)

    override fun toString(): String = "IwPmkidCand(flags=$flags, index=$index, bssid=$bssid)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IwPmkidCand> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IwPmkidCand",
                    fields =
                        listOf(
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("index", 4L, 4L),
                            FieldSpec("bssid", Sockaddr.typeLayout().sizeBytes, Sockaddr.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IwPmkidCand(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (Sockaddr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bssid")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.flags)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.index)
                    (Sockaddr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bssid"), value.bssid)
                },
            )

        public fun typeLayout(): StructTypeLayout<IwPmkidCand> = TYPE_LAYOUT
    }
}

public open class IwStatistics(
    public var status: U16,
    public var qual: IwQuality,
    public var discard: IwDiscarded,
    public var miss: IwMissed,
) {
    public open fun clone(): IwStatistics = IwStatistics(status, qual, discard, miss)

    override fun toString(): String = "IwStatistics(status=$status, qual=$qual, discard=$discard, miss=$miss)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IwStatistics> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IwStatistics",
                    fields =
                        listOf(
                            FieldSpec("status", 2L, 2L),
                            FieldSpec("qual", 4L, 1L),
                            FieldSpec("discard", 20L, 4L),
                            FieldSpec("miss", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IwStatistics(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (IwQuality.typeLayout()).readNative(addr + 2L),
                        (IwDiscarded.typeLayout()).readNative(addr + 8L),
                        (IwMissed.typeLayout()).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.status)
                    (IwQuality.typeLayout()).writeNative(addr + 2L, value.qual)
                    (IwDiscarded.typeLayout()).writeNative(addr + 8L, value.discard)
                    (IwMissed.typeLayout()).writeNative(addr + 28L, value.miss)
                },
            )

        public fun typeLayout(): StructTypeLayout<IwStatistics> = TYPE_LAYOUT
    }
}

public open class IwRange(
    public var throughput: U32,
    public var minNwid: U32,
    public var maxNwid: U32,
    public var oldNumChannels: U16,
    public var oldNumFrequency: U8,
    public var scanCapa: U8,
    public var eventCapa: UIntArray,
    public var sensitivity: S32,
    public var maxQual: IwQuality,
    public var avgQual: IwQuality,
    public var numBitrates: U8,
    public var bitrate: IntArray,
    public var minRts: S32,
    public var maxRts: S32,
    public var minFrag: S32,
    public var maxFrag: S32,
    public var minPmp: S32,
    public var maxPmp: S32,
    public var minPmt: S32,
    public var maxPmt: S32,
    public var pmpFlags: U16,
    public var pmtFlags: U16,
    public var pmCapa: U16,
    public var encodingSize: UShortArray,
    public var numEncodingSizes: U8,
    public var maxEncodingTokens: U8,
    public var encodingLoginIndex: U8,
    public var txpowerCapa: U16,
    public var numTxpower: U8,
    public var txpower: IntArray,
    public var weVersionCompiled: U8,
    public var weVersionSource: U8,
    public var retryCapa: U16,
    public var retryFlags: U16,
    public var rTimeFlags: U16,
    public var minRetry: S32,
    public var maxRetry: S32,
    public var minRTime: S32,
    public var maxRTime: S32,
    public var numChannels: U16,
    public var numFrequency: U8,
    public var freq: List<IwFreq>,
    public var encCapa: U32,
) {
    public open fun clone(): IwRange = IwRange(throughput, minNwid, maxNwid, oldNumChannels, oldNumFrequency, scanCapa, eventCapa, sensitivity, maxQual, avgQual, numBitrates, bitrate, minRts, maxRts, minFrag, maxFrag, minPmp, maxPmp, minPmt, maxPmt, pmpFlags, pmtFlags, pmCapa, encodingSize, numEncodingSizes, maxEncodingTokens, encodingLoginIndex, txpowerCapa, numTxpower, txpower, weVersionCompiled, weVersionSource, retryCapa, retryFlags, rTimeFlags, minRetry, maxRetry, minRTime, maxRTime, numChannels, numFrequency, freq, encCapa)

    override fun toString(): String = "IwRange(throughput=$throughput, minNwid=$minNwid, maxNwid=$maxNwid, oldNumChannels=$oldNumChannels, oldNumFrequency=$oldNumFrequency, scanCapa=$scanCapa, eventCapa=$eventCapa, sensitivity=$sensitivity, maxQual=$maxQual, avgQual=$avgQual, numBitrates=$numBitrates, bitrate=$bitrate, minRts=$minRts, maxRts=$maxRts, minFrag=$minFrag, maxFrag=$maxFrag, minPmp=$minPmp, maxPmp=$maxPmp, minPmt=$minPmt, maxPmt=$maxPmt, pmpFlags=$pmpFlags, pmtFlags=$pmtFlags, pmCapa=$pmCapa, encodingSize=$encodingSize, numEncodingSizes=$numEncodingSizes, maxEncodingTokens=$maxEncodingTokens, encodingLoginIndex=$encodingLoginIndex, txpowerCapa=$txpowerCapa, numTxpower=$numTxpower, txpower=$txpower, weVersionCompiled=$weVersionCompiled, weVersionSource=$weVersionSource, retryCapa=$retryCapa, retryFlags=$retryFlags, rTimeFlags=$rTimeFlags, minRetry=$minRetry, maxRetry=$maxRetry, minRTime=$minRTime, maxRTime=$maxRTime, numChannels=$numChannels, numFrequency=$numFrequency, freq=$freq, encCapa=$encCapa)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IwRange> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IwRange",
                    fields =
                        listOf(
                            FieldSpec("throughput", 4L, 4L),
                            FieldSpec("minNwid", 4L, 4L),
                            FieldSpec("maxNwid", 4L, 4L),
                            FieldSpec("oldNumChannels", 2L, 2L),
                            FieldSpec("oldNumFrequency", 1L, 1L),
                            FieldSpec("scanCapa", 1L, 1L),
                            FieldSpec("eventCapa", 24L, 4L),
                            FieldSpec("sensitivity", 4L, 4L),
                            FieldSpec("maxQual", 4L, 1L),
                            FieldSpec("avgQual", 4L, 1L),
                            FieldSpec("numBitrates", 1L, 1L),
                            FieldSpec("bitrate", ((IW_MAX_BITRATES).toLong() * (PrimitiveLayouts.I32).strideBytes), 4L),
                            FieldSpec("minRts", 4L, 4L),
                            FieldSpec("maxRts", 4L, 4L),
                            FieldSpec("minFrag", 4L, 4L),
                            FieldSpec("maxFrag", 4L, 4L),
                            FieldSpec("minPmp", 4L, 4L),
                            FieldSpec("maxPmp", 4L, 4L),
                            FieldSpec("minPmt", 4L, 4L),
                            FieldSpec("maxPmt", 4L, 4L),
                            FieldSpec("pmpFlags", 2L, 2L),
                            FieldSpec("pmtFlags", 2L, 2L),
                            FieldSpec("pmCapa", 2L, 2L),
                            FieldSpec("encodingSize", ((IW_MAX_ENCODING_SIZES).toLong() * (PrimitiveLayouts.U16).strideBytes), 2L),
                            FieldSpec("numEncodingSizes", 1L, 1L),
                            FieldSpec("maxEncodingTokens", 1L, 1L),
                            FieldSpec("encodingLoginIndex", 1L, 1L),
                            FieldSpec("txpowerCapa", 2L, 2L),
                            FieldSpec("numTxpower", 1L, 1L),
                            FieldSpec("txpower", ((IW_MAX_TXPOWER).toLong() * (PrimitiveLayouts.I32).strideBytes), 4L),
                            FieldSpec("weVersionCompiled", 1L, 1L),
                            FieldSpec("weVersionSource", 1L, 1L),
                            FieldSpec("retryCapa", 2L, 2L),
                            FieldSpec("retryFlags", 2L, 2L),
                            FieldSpec("rTimeFlags", 2L, 2L),
                            FieldSpec("minRetry", 4L, 4L),
                            FieldSpec("maxRetry", 4L, 4L),
                            FieldSpec("minRTime", 4L, 4L),
                            FieldSpec("maxRTime", 4L, 4L),
                            FieldSpec("numChannels", 2L, 2L),
                            FieldSpec("numFrequency", 1L, 1L),
                            FieldSpec("freq", ((IW_MAX_FREQUENCIES).toLong() * (IwFreq.typeLayout()).strideBytes), 4L),
                            FieldSpec("encCapa", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IwRange(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U16).readNative(addr + 12L),
                        (PrimitiveLayouts.U8).readNative(addr + 14L),
                        (PrimitiveLayouts.U8).readNative(addr + 15L),
                        (PrimitiveArrayLayouts.uIntArray(6)).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 40L),
                        (IwQuality.typeLayout()).readNative(addr + 44L),
                        (IwQuality.typeLayout()).readNative(addr + 48L),
                        (PrimitiveLayouts.U8).readNative(addr + 52L),
                        (PrimitiveArrayLayouts.intArray(IW_MAX_BITRATES)).readNative(addr + 56L),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("minRts")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxRts")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("minFrag")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxFrag")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("minPmp")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxPmp")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("minPmt")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxPmt")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pmpFlags")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pmtFlags")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pmCapa")),
                        (PrimitiveArrayLayouts.uShortArray(IW_MAX_ENCODING_SIZES)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("encodingSize")),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numEncodingSizes")),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxEncodingTokens")),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("encodingLoginIndex")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("txpowerCapa")),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numTxpower")),
                        (PrimitiveArrayLayouts.intArray(IW_MAX_TXPOWER)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("txpower")),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("weVersionCompiled")),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("weVersionSource")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("retryCapa")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("retryFlags")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rTimeFlags")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("minRetry")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxRetry")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("minRTime")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxRTime")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numChannels")),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numFrequency")),
                        (fixedListTypeLayout(IwFreq.typeLayout(), IW_MAX_FREQUENCIES)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freq")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("encCapa")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.throughput)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.minNwid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.maxNwid)
                    (PrimitiveLayouts.U16).writeNative(addr + 12L, value.oldNumChannels)
                    (PrimitiveLayouts.U8).writeNative(addr + 14L, value.oldNumFrequency)
                    (PrimitiveLayouts.U8).writeNative(addr + 15L, value.scanCapa)
                    (PrimitiveArrayLayouts.uIntArray(6)).writeNative(addr + 16L, value.eventCapa)
                    (PrimitiveLayouts.I32).writeNative(addr + 40L, value.sensitivity)
                    (IwQuality.typeLayout()).writeNative(addr + 44L, value.maxQual)
                    (IwQuality.typeLayout()).writeNative(addr + 48L, value.avgQual)
                    (PrimitiveLayouts.U8).writeNative(addr + 52L, value.numBitrates)
                    (PrimitiveArrayLayouts.intArray(IW_MAX_BITRATES)).writeNative(addr + 56L, value.bitrate)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("minRts"), value.minRts)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxRts"), value.maxRts)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("minFrag"), value.minFrag)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxFrag"), value.maxFrag)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("minPmp"), value.minPmp)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxPmp"), value.maxPmp)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("minPmt"), value.minPmt)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxPmt"), value.maxPmt)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pmpFlags"), value.pmpFlags)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pmtFlags"), value.pmtFlags)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pmCapa"), value.pmCapa)
                    (PrimitiveArrayLayouts.uShortArray(IW_MAX_ENCODING_SIZES)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("encodingSize"), value.encodingSize)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numEncodingSizes"), value.numEncodingSizes)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxEncodingTokens"), value.maxEncodingTokens)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("encodingLoginIndex"), value.encodingLoginIndex)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("txpowerCapa"), value.txpowerCapa)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numTxpower"), value.numTxpower)
                    (PrimitiveArrayLayouts.intArray(IW_MAX_TXPOWER)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("txpower"), value.txpower)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("weVersionCompiled"), value.weVersionCompiled)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("weVersionSource"), value.weVersionSource)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("retryCapa"), value.retryCapa)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("retryFlags"), value.retryFlags)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rTimeFlags"), value.rTimeFlags)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("minRetry"), value.minRetry)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxRetry"), value.maxRetry)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("minRTime"), value.minRTime)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxRTime"), value.maxRTime)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numChannels"), value.numChannels)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numFrequency"), value.numFrequency)
                    (fixedListTypeLayout(IwFreq.typeLayout(), IW_MAX_FREQUENCIES)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freq"), value.freq)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("encCapa"), value.encCapa)
                },
            )

        public fun typeLayout(): StructTypeLayout<IwRange> = TYPE_LAYOUT
    }
}

public open class IwPrivArgs(
    public var cmd: U32,
    public var setArgs: U16,
    public var getArgs: U16,
    public var name: UByteArray,
) {
    public open fun clone(): IwPrivArgs = IwPrivArgs(cmd, setArgs, getArgs, name)

    override fun toString(): String = "IwPrivArgs(cmd=$cmd, setArgs=$setArgs, getArgs=$getArgs, name=$name)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IwPrivArgs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IwPrivArgs",
                    fields =
                        listOf(
                            FieldSpec("cmd", 4L, 4L),
                            FieldSpec("setArgs", 2L, 2L),
                            FieldSpec("getArgs", 2L, 2L),
                            FieldSpec("name", ((IFNAMSIZ).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IwPrivArgs(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (PrimitiveArrayLayouts.uByteArray((IFNAMSIZ).toInt())).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cmd)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.setArgs)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.getArgs)
                    (PrimitiveArrayLayouts.uByteArray((IFNAMSIZ).toInt())).writeNative(addr + 8L, value.name)
                },
            )

        public fun typeLayout(): StructTypeLayout<IwPrivArgs> = TYPE_LAYOUT
    }
}

// #include <linux/eventpoll.h>
public open class EpollParams(
    public var busyPollUsecs: UInt,
    public var busyPollBudget: UShort,
    public var preferBusyPoll: UByte,
    public var pad: UByte,
) {
    public open fun clone(): EpollParams = EpollParams(busyPollUsecs, busyPollBudget, preferBusyPoll, pad)

    override fun toString(): String = "EpollParams(busyPollUsecs=$busyPollUsecs, busyPollBudget=$busyPollBudget, preferBusyPoll=$preferBusyPoll, pad=$pad)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<EpollParams> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "EpollParams",
                    fields =
                        listOf(
                            FieldSpec("busyPollUsecs", 4L, 4L),
                            FieldSpec("busyPollBudget", 2L, 2L),
                            FieldSpec("preferBusyPoll", 1L, 1L),
                            FieldSpec("pad", 1L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    EpollParams(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U8).readNative(addr + 6L),
                        (PrimitiveLayouts.U8).readNative(addr + 7L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.busyPollUsecs)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.busyPollBudget)
                    (PrimitiveLayouts.U8).writeNative(addr + 6L, value.preferBusyPoll)
                    (PrimitiveLayouts.U8).writeNative(addr + 7L, value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<EpollParams> = TYPE_LAYOUT
    }
}

public open class PthreadMutexattrT(
    public var size: UByteArray,
) {
    public open fun clone(): PthreadMutexattrT = PthreadMutexattrT(size)

    override fun toString(): String = "PthreadMutexattrT(size=$size)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexattrT",
                    fields =
                        listOf(
                            FieldSpec("size", ((SIZEOF_PTHREAD_MUTEXATTR_T).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexattrT(
                        (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_MUTEXATTR_T)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_MUTEXATTR_T)).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexattrT> = TYPE_LAYOUT
    }
}

public open class PthreadRwlockattrT(
    public var size: UByteArray,
) {
    public open fun clone(): PthreadRwlockattrT = PthreadRwlockattrT(size)

    override fun toString(): String = "PthreadRwlockattrT(size=$size)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockattrT",
                    fields =
                        listOf(
                            FieldSpec("size", ((SIZEOF_PTHREAD_RWLOCKATTR_T).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockattrT(
                        (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_RWLOCKATTR_T)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_RWLOCKATTR_T)).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockattrT> = TYPE_LAYOUT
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

public open class PthreadBarrierattrT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout(),
) {
    public var size: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(size: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(size, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadBarrierattrT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadBarrierattrT(ptr, layout) }, { it.size })

    public open fun clone(): PthreadBarrierattrT = PthreadBarrierattrT(size, fieldLayout)

    public companion object {
        public operator fun invoke(size: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadBarrierattrT = PthreadBarrierattrT(size, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadBarrierattrT = PthreadBarrierattrT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadBarrierattrT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_BARRIERATTR_T), 4L), { ptr, layout -> PthreadBarrierattrT(ptr, layout) }, { it.size })
    }
}

public open class FanotifyEventMetadata(
    public var eventLen: U32,
    public var vers: U8,
    public var reserved: U8,
    public var metadataLen: U16,
    public var mask: U64,
    public var fd: CInt,
    public var pid: CInt,
) {
    public open fun clone(): FanotifyEventMetadata = FanotifyEventMetadata(eventLen, vers, reserved, metadataLen, mask, fd, pid)

    override fun toString(): String = "FanotifyEventMetadata(eventLen=$eventLen, vers=$vers, reserved=$reserved, metadataLen=$metadataLen, mask=$mask, fd=$fd, pid=$pid)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FanotifyEventMetadata> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FanotifyEventMetadata",
                    fields =
                        listOf(
                            FieldSpec("eventLen", 4L, 4L),
                            FieldSpec("vers", 1L, 1L),
                            FieldSpec("reserved", 1L, 1L),
                            FieldSpec("metadataLen", 2L, 2L),
                            FieldSpec("mask", 8L, 8L),
                            FieldSpec("fd", 4L, 4L),
                            FieldSpec("pid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 8L,
                ),
                { addr ->
                    FanotifyEventMetadata(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 4L),
                        (PrimitiveLayouts.U8).readNative(addr + 5L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.eventLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.vers)
                    (PrimitiveLayouts.U8).writeNative(addr + 5L, value.reserved)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.metadataLen)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.mask)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.fd)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.pid)
                },
            )

        public fun typeLayout(): StructTypeLayout<FanotifyEventMetadata> = TYPE_LAYOUT
    }
}

// linux/ptpClock.h
public open class PtpSysOffset(
    public var nSamples: CUint,
    public var rsv: UIntArray,
    // Note(garando): replace length with `2 * PTP_MAX_SAMPLES + 1` when supported
    public var ts: List<PtpClockTime>,
) {
    public open fun clone(): PtpSysOffset = PtpSysOffset(nSamples, rsv, ts)

    override fun toString(): String = "PtpSysOffset(nSamples=$nSamples, rsv=$rsv, ts=$ts)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtpSysOffset> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtpSysOffset",
                    fields =
                        listOf(
                            FieldSpec("nSamples", 4L, 4L),
                            FieldSpec("rsv", 12L, 4L),
                            FieldSpec("ts", 816L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtpSysOffset(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveArrayLayouts.uIntArray(3)).readNative(addr + 4L),
                        (fixedListTypeLayout(PtpClockTime.typeLayout(), 51)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.nSamples)
                    (PrimitiveArrayLayouts.uIntArray(3)).writeNative(addr + 4L, value.rsv)
                    (fixedListTypeLayout(PtpClockTime.typeLayout(), 51)).writeNative(addr + 16L, value.ts)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtpSysOffset> = TYPE_LAYOUT
    }
}

public open class PtpPinDesc(
    public var name: UByteArray,
    public var index: CUint,
    public var func: CUint,
    public var chan: CUint,
    public var rsv: UIntArray,
) {
    public open fun clone(): PtpPinDesc = PtpPinDesc(name, index, func, chan, rsv)

    override fun toString(): String = "PtpPinDesc(name=$name, index=$index, func=$func, chan=$chan, rsv=$rsv)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtpPinDesc> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtpPinDesc",
                    fields =
                        listOf(
                            FieldSpec("name", 64L, 1L),
                            FieldSpec("index", 4L, 4L),
                            FieldSpec("func", 4L, 4L),
                            FieldSpec("chan", 4L, 4L),
                            FieldSpec("rsv", 20L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtpPinDesc(
                        (PrimitiveArrayLayouts.uByteArray(64)).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 64L),
                        (PrimitiveLayouts.U32).readNative(addr + 68L),
                        (PrimitiveLayouts.U32).readNative(addr + 72L),
                        (PrimitiveArrayLayouts.uIntArray(5)).readNative(addr + 76L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(64)).writeNative(addr, value.name)
                    (PrimitiveLayouts.U32).writeNative(addr + 64L, value.index)
                    (PrimitiveLayouts.U32).writeNative(addr + 68L, value.func)
                    (PrimitiveLayouts.U32).writeNative(addr + 72L, value.chan)
                    (PrimitiveArrayLayouts.uIntArray(5)).writeNative(addr + 76L, value.rsv)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtpPinDesc> = TYPE_LAYOUT
    }
}

public open class PtpClockCaps(
    public var maxAdj: CInt,
    public var nAlarm: CInt,
    public var nExtTs: CInt,
    public var nPerOut: CInt,
    public var pps: CInt,
    public var nPins: CInt,
    public var crossTimestamping: CInt,
    public var adjustPhase: CInt,
    public var maxPhaseAdj: CInt,
    public var rsv: IntArray,
) {
    public open fun clone(): PtpClockCaps = PtpClockCaps(maxAdj, nAlarm, nExtTs, nPerOut, pps, nPins, crossTimestamping, adjustPhase, maxPhaseAdj, rsv)

    override fun toString(): String = "PtpClockCaps(maxAdj=$maxAdj, nAlarm=$nAlarm, nExtTs=$nExtTs, nPerOut=$nPerOut, pps=$pps, nPins=$nPins, crossTimestamping=$crossTimestamping, adjustPhase=$adjustPhase, maxPhaseAdj=$maxPhaseAdj, rsv=$rsv)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtpClockCaps> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtpClockCaps",
                    fields =
                        listOf(
                            FieldSpec("maxAdj", 4L, 4L),
                            FieldSpec("nAlarm", 4L, 4L),
                            FieldSpec("nExtTs", 4L, 4L),
                            FieldSpec("nPerOut", 4L, 4L),
                            FieldSpec("pps", 4L, 4L),
                            FieldSpec("nPins", 4L, 4L),
                            FieldSpec("crossTimestamping", 4L, 4L),
                            FieldSpec("adjustPhase", 4L, 4L),
                            FieldSpec("maxPhaseAdj", 4L, 4L),
                            FieldSpec("rsv", 44L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtpClockCaps(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + 28L),
                        (PrimitiveLayouts.I32).readNative(addr + 32L),
                        (PrimitiveArrayLayouts.intArray(11)).readNative(addr + 36L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.maxAdj)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.nAlarm)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.nExtTs)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.nPerOut)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.pps)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.nPins)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.crossTimestamping)
                    (PrimitiveLayouts.I32).writeNative(addr + 28L, value.adjustPhase)
                    (PrimitiveLayouts.I32).writeNative(addr + 32L, value.maxPhaseAdj)
                    (PrimitiveArrayLayouts.intArray(11)).writeNative(addr + 36L, value.rsv)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtpClockCaps> = TYPE_LAYOUT
    }
}

// linux/ifXdp.h
public open class SockaddrXdp(
    public var sxdpFamily: U16,
    public var sxdpFlags: U16,
    public var sxdpIfindex: U32,
    public var sxdpQueueId: U32,
    public var sxdpSharedUmemFd: U32,
) {
    public open fun clone(): SockaddrXdp = SockaddrXdp(sxdpFamily, sxdpFlags, sxdpIfindex, sxdpQueueId, sxdpSharedUmemFd)

    override fun toString(): String = "SockaddrXdp(sxdpFamily=$sxdpFamily, sxdpFlags=$sxdpFlags, sxdpIfindex=$sxdpIfindex, sxdpQueueId=$sxdpQueueId, sxdpSharedUmemFd=$sxdpSharedUmemFd)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrXdp> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrXdp",
                    fields =
                        listOf(
                            FieldSpec("sxdpFamily", 2L, 2L),
                            FieldSpec("sxdpFlags", 2L, 2L),
                            FieldSpec("sxdpIfindex", 4L, 4L),
                            FieldSpec("sxdpQueueId", 4L, 4L),
                            FieldSpec("sxdpSharedUmemFd", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrXdp(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sxdpFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sxdpFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.sxdpIfindex)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.sxdpQueueId)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.sxdpSharedUmemFd)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrXdp> = TYPE_LAYOUT
    }
}

public open class XdpRingOffset(
    public var producer: U64,
    public var consumer: U64,
    public var desc: U64,
    public var flags: U64,
) {
    public open fun clone(): XdpRingOffset = XdpRingOffset(producer, consumer, desc, flags)

    override fun toString(): String = "XdpRingOffset(producer=$producer, consumer=$consumer, desc=$desc, flags=$flags)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<XdpRingOffset> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "XdpRingOffset",
                    fields =
                        listOf(
                            FieldSpec("producer", 8L, 8L),
                            FieldSpec("consumer", 8L, 8L),
                            FieldSpec("desc", 8L, 8L),
                            FieldSpec("flags", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    XdpRingOffset(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.producer)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.consumer)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.desc)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.flags)
                },
            )

        public fun typeLayout(): StructTypeLayout<XdpRingOffset> = TYPE_LAYOUT
    }
}

public open class XdpMmapOffsets(
    public var rx: XdpRingOffset,
    public var tx: XdpRingOffset,
    public var fr: XdpRingOffset,
    public var cr: XdpRingOffset,
) {
    public open fun clone(): XdpMmapOffsets = XdpMmapOffsets(rx, tx, fr, cr)

    override fun toString(): String = "XdpMmapOffsets(rx=$rx, tx=$tx, fr=$fr, cr=$cr)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<XdpMmapOffsets> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "XdpMmapOffsets",
                    fields =
                        listOf(
                            FieldSpec("rx", 32L, 8L),
                            FieldSpec("tx", 32L, 8L),
                            FieldSpec("fr", 32L, 8L),
                            FieldSpec("cr", 32L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    XdpMmapOffsets(
                        (XdpRingOffset.typeLayout()).readNative(addr),
                        (XdpRingOffset.typeLayout()).readNative(addr + 32L),
                        (XdpRingOffset.typeLayout()).readNative(addr + 64L),
                        (XdpRingOffset.typeLayout()).readNative(addr + 96L),
                    )
                },
                { addr, value ->
                    (XdpRingOffset.typeLayout()).writeNative(addr, value.rx)
                    (XdpRingOffset.typeLayout()).writeNative(addr + 32L, value.tx)
                    (XdpRingOffset.typeLayout()).writeNative(addr + 64L, value.fr)
                    (XdpRingOffset.typeLayout()).writeNative(addr + 96L, value.cr)
                },
            )

        public fun typeLayout(): StructTypeLayout<XdpMmapOffsets> = TYPE_LAYOUT
    }
}

public open class XdpRingOffsetV1(
    public var producer: U64,
    public var consumer: U64,
    public var desc: U64,
) {
    public open fun clone(): XdpRingOffsetV1 = XdpRingOffsetV1(producer, consumer, desc)

    override fun toString(): String = "XdpRingOffsetV1(producer=$producer, consumer=$consumer, desc=$desc)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<XdpRingOffsetV1> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "XdpRingOffsetV1",
                    fields =
                        listOf(
                            FieldSpec("producer", 8L, 8L),
                            FieldSpec("consumer", 8L, 8L),
                            FieldSpec("desc", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    XdpRingOffsetV1(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.producer)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.consumer)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.desc)
                },
            )

        public fun typeLayout(): StructTypeLayout<XdpRingOffsetV1> = TYPE_LAYOUT
    }
}

public open class XdpMmapOffsetsV1(
    public var rx: XdpRingOffsetV1,
    public var tx: XdpRingOffsetV1,
    public var fr: XdpRingOffsetV1,
    public var cr: XdpRingOffsetV1,
) {
    public open fun clone(): XdpMmapOffsetsV1 = XdpMmapOffsetsV1(rx, tx, fr, cr)

    override fun toString(): String = "XdpMmapOffsetsV1(rx=$rx, tx=$tx, fr=$fr, cr=$cr)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<XdpMmapOffsetsV1> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "XdpMmapOffsetsV1",
                    fields =
                        listOf(
                            FieldSpec("rx", 24L, 8L),
                            FieldSpec("tx", 24L, 8L),
                            FieldSpec("fr", 24L, 8L),
                            FieldSpec("cr", 24L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    XdpMmapOffsetsV1(
                        (XdpRingOffsetV1.typeLayout()).readNative(addr),
                        (XdpRingOffsetV1.typeLayout()).readNative(addr + 24L),
                        (XdpRingOffsetV1.typeLayout()).readNative(addr + 48L),
                        (XdpRingOffsetV1.typeLayout()).readNative(addr + 72L),
                    )
                },
                { addr, value ->
                    (XdpRingOffsetV1.typeLayout()).writeNative(addr, value.rx)
                    (XdpRingOffsetV1.typeLayout()).writeNative(addr + 24L, value.tx)
                    (XdpRingOffsetV1.typeLayout()).writeNative(addr + 48L, value.fr)
                    (XdpRingOffsetV1.typeLayout()).writeNative(addr + 72L, value.cr)
                },
            )

        public fun typeLayout(): StructTypeLayout<XdpMmapOffsetsV1> = TYPE_LAYOUT
    }
}

public open class XdpUmemReg(
    public var addr: U64,
    public var len: U64,
    public var chunkSize: U32,
    public var headroom: U32,
    public var flags: U32,
    public var txMetadataLen: U32,
) {
    public open fun clone(): XdpUmemReg = XdpUmemReg(addr, len, chunkSize, headroom, flags, txMetadataLen)

    override fun toString(): String = "XdpUmemReg(addr=$addr, len=$len, chunkSize=$chunkSize, headroom=$headroom, flags=$flags, txMetadataLen=$txMetadataLen)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<XdpUmemReg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "XdpUmemReg",
                    fields =
                        listOf(
                            FieldSpec("addr", 8L, 8L),
                            FieldSpec("len", 8L, 8L),
                            FieldSpec("chunkSize", 4L, 4L),
                            FieldSpec("headroom", 4L, 4L),
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("txMetadataLen", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    XdpUmemReg(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.addr)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.len)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.chunkSize)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.headroom)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.flags)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.txMetadataLen)
                },
            )

        public fun typeLayout(): StructTypeLayout<XdpUmemReg> = TYPE_LAYOUT
    }
}

public open class XdpUmemRegV1(
    public var addr: U64,
    public var len: U64,
    public var chunkSize: U32,
    public var headroom: U32,
) {
    public open fun clone(): XdpUmemRegV1 = XdpUmemRegV1(addr, len, chunkSize, headroom)

    override fun toString(): String = "XdpUmemRegV1(addr=$addr, len=$len, chunkSize=$chunkSize, headroom=$headroom)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<XdpUmemRegV1> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "XdpUmemRegV1",
                    fields =
                        listOf(
                            FieldSpec("addr", 8L, 8L),
                            FieldSpec("len", 8L, 8L),
                            FieldSpec("chunkSize", 4L, 4L),
                            FieldSpec("headroom", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    XdpUmemRegV1(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.addr)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.len)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.chunkSize)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.headroom)
                },
            )

        public fun typeLayout(): StructTypeLayout<XdpUmemRegV1> = TYPE_LAYOUT
    }
}

public open class XdpStatistics(
    public var rxDropped: U64,
    public var rxInvalidDescs: U64,
    public var txInvalidDescs: U64,
    public var rxRingFull: U64,
    public var rxFillRingEmptyDescs: U64,
    public var txRingEmptyDescs: U64,
) {
    public open fun clone(): XdpStatistics = XdpStatistics(rxDropped, rxInvalidDescs, txInvalidDescs, rxRingFull, rxFillRingEmptyDescs, txRingEmptyDescs)

    override fun toString(): String = "XdpStatistics(rxDropped=$rxDropped, rxInvalidDescs=$rxInvalidDescs, txInvalidDescs=$txInvalidDescs, rxRingFull=$rxRingFull, rxFillRingEmptyDescs=$rxFillRingEmptyDescs, txRingEmptyDescs=$txRingEmptyDescs)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<XdpStatistics> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "XdpStatistics",
                    fields =
                        listOf(
                            FieldSpec("rxDropped", 8L, 8L),
                            FieldSpec("rxInvalidDescs", 8L, 8L),
                            FieldSpec("txInvalidDescs", 8L, 8L),
                            FieldSpec("rxRingFull", 8L, 8L),
                            FieldSpec("rxFillRingEmptyDescs", 8L, 8L),
                            FieldSpec("txRingEmptyDescs", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    XdpStatistics(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.rxDropped)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.rxInvalidDescs)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.txInvalidDescs)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.rxRingFull)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.rxFillRingEmptyDescs)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.txRingEmptyDescs)
                },
            )

        public fun typeLayout(): StructTypeLayout<XdpStatistics> = TYPE_LAYOUT
    }
}

public open class XdpStatisticsV1(
    public var rxDropped: U64,
    public var rxInvalidDescs: U64,
    public var txInvalidDescs: U64,
) {
    public open fun clone(): XdpStatisticsV1 = XdpStatisticsV1(rxDropped, rxInvalidDescs, txInvalidDescs)

    override fun toString(): String = "XdpStatisticsV1(rxDropped=$rxDropped, rxInvalidDescs=$rxInvalidDescs, txInvalidDescs=$txInvalidDescs)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<XdpStatisticsV1> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "XdpStatisticsV1",
                    fields =
                        listOf(
                            FieldSpec("rxDropped", 8L, 8L),
                            FieldSpec("rxInvalidDescs", 8L, 8L),
                            FieldSpec("txInvalidDescs", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    XdpStatisticsV1(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.rxDropped)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.rxInvalidDescs)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.txInvalidDescs)
                },
            )

        public fun typeLayout(): StructTypeLayout<XdpStatisticsV1> = TYPE_LAYOUT
    }
}

public open class XdpOptions(
    public var flags: U32,
) {
    public open fun clone(): XdpOptions = XdpOptions(flags)

    override fun toString(): String = "XdpOptions(flags=$flags)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<XdpOptions> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "XdpOptions",
                    fields =
                        listOf(
                            FieldSpec("flags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    XdpOptions(
                        (PrimitiveLayouts.U32).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.flags)
                },
            )

        public fun typeLayout(): StructTypeLayout<XdpOptions> = TYPE_LAYOUT
    }
}

public open class XdpDesc(
    public var addr: U64,
    public var len: U32,
    public var options: U32,
) {
    public open fun clone(): XdpDesc = XdpDesc(addr, len, options)

    override fun toString(): String = "XdpDesc(addr=$addr, len=$len, options=$options)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<XdpDesc> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "XdpDesc",
                    fields =
                        listOf(
                            FieldSpec("addr", 8L, 8L),
                            FieldSpec("len", 4L, 4L),
                            FieldSpec("options", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    XdpDesc(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.addr)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.len)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.options)
                },
            )

        public fun typeLayout(): StructTypeLayout<XdpDesc> = TYPE_LAYOUT
    }
}

public open class XskTxMetadataCompletion(
    public var txTimestamp: U64,
) {
    public open fun clone(): XskTxMetadataCompletion = XskTxMetadataCompletion(txTimestamp)

    override fun toString(): String = "XskTxMetadataCompletion(txTimestamp=$txTimestamp)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<XskTxMetadataCompletion> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "XskTxMetadataCompletion",
                    fields =
                        listOf(
                            FieldSpec("txTimestamp", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    XskTxMetadataCompletion(
                        (PrimitiveLayouts.U64).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.txTimestamp)
                },
            )

        public fun typeLayout(): StructTypeLayout<XskTxMetadataCompletion> = TYPE_LAYOUT
    }
}

public open class XskTxMetadataRequest(
    public var csumStart: U16,
    public var csumOffset: U16,
) {
    public open fun clone(): XskTxMetadataRequest = XskTxMetadataRequest(csumStart, csumOffset)

    override fun toString(): String = "XskTxMetadataRequest(csumStart=$csumStart, csumOffset=$csumOffset)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<XskTxMetadataRequest> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "XskTxMetadataRequest",
                    fields =
                        listOf(
                            FieldSpec("csumStart", 2L, 2L),
                            FieldSpec("csumOffset", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    XskTxMetadataRequest(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.csumStart)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.csumOffset)
                },
            )

        public fun typeLayout(): StructTypeLayout<XskTxMetadataRequest> = TYPE_LAYOUT
    }
}

// linux/mount.h
public open class MountAttr(
    public var attrSet: U64,
    public var attrClr: U64,
    public var propagation: U64,
    public var usernsFd: U64,
) {
    public open fun clone(): MountAttr = MountAttr(attrSet, attrClr, propagation, usernsFd)

    override fun toString(): String = "MountAttr(attrSet=$attrSet, attrClr=$attrClr, propagation=$propagation, usernsFd=$usernsFd)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MountAttr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MountAttr",
                    fields =
                        listOf(
                            FieldSpec("attrSet", 8L, 8L),
                            FieldSpec("attrClr", 8L, 8L),
                            FieldSpec("propagation", 8L, 8L),
                            FieldSpec("usernsFd", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MountAttr(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.attrSet)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.attrClr)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.propagation)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.usernsFd)
                },
            )

        public fun typeLayout(): StructTypeLayout<MountAttr> = TYPE_LAYOUT
    }
}

// linux/nsfs.h
public open class MntNsInfo(
    public var size: U32,
    public var nrMounts: U32,
    public var mntNsId: U64,
) {
    public open fun clone(): MntNsInfo = MntNsInfo(size, nrMounts, mntNsId)

    override fun toString(): String = "MntNsInfo(size=$size, nrMounts=$nrMounts, mntNsId=$mntNsId)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MntNsInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MntNsInfo",
                    fields =
                        listOf(
                            FieldSpec("size", 4L, 4L),
                            FieldSpec("nrMounts", 4L, 4L),
                            FieldSpec("mntNsId", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MntNsInfo(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.size)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.nrMounts)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.mntNsId)
                },
            )

        public fun typeLayout(): StructTypeLayout<MntNsInfo> = TYPE_LAYOUT
    }
}

public open class PidfdInfo(
    public var mask: U64,
    public var cgroupid: U64,
    public var pid: U32,
    public var tgid: U32,
    public var ppid: U32,
    public var ruid: U32,
    public var rgid: U32,
    public var euid: U32,
    public var egid: U32,
    public var suid: U32,
    public var sgid: U32,
    public var fsuid: U32,
    public var fsgid: U32,
    public var exitCode: S32,
) {
    public open fun clone(): PidfdInfo = PidfdInfo(mask, cgroupid, pid, tgid, ppid, ruid, rgid, euid, egid, suid, sgid, fsuid, fsgid, exitCode)

    override fun toString(): String = "PidfdInfo(mask=$mask, cgroupid=$cgroupid, pid=$pid, tgid=$tgid, ppid=$ppid, ruid=$ruid, rgid=$rgid, euid=$euid, egid=$egid, suid=$suid, sgid=$sgid, fsuid=$fsuid, fsgid=$fsgid, exitCode=$exitCode)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PidfdInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PidfdInfo",
                    fields =
                        listOf(
                            FieldSpec("mask", 8L, 8L),
                            FieldSpec("cgroupid", 8L, 8L),
                            FieldSpec("pid", 4L, 4L),
                            FieldSpec("tgid", 4L, 4L),
                            FieldSpec("ppid", 4L, 4L),
                            FieldSpec("ruid", 4L, 4L),
                            FieldSpec("rgid", 4L, 4L),
                            FieldSpec("euid", 4L, 4L),
                            FieldSpec("egid", 4L, 4L),
                            FieldSpec("suid", 4L, 4L),
                            FieldSpec("sgid", 4L, 4L),
                            FieldSpec("fsuid", 4L, 4L),
                            FieldSpec("fsgid", 4L, 4L),
                            FieldSpec("exitCode", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PidfdInfo(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 44L),
                        (PrimitiveLayouts.U32).readNative(addr + 48L),
                        (PrimitiveLayouts.U32).readNative(addr + 52L),
                        (PrimitiveLayouts.U32).readNative(addr + 56L),
                        (PrimitiveLayouts.I32).readNative(addr + 60L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.mask)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.cgroupid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.pid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.tgid)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.ppid)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.ruid)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.rgid)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.euid)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.egid)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.suid)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.sgid)
                    (PrimitiveLayouts.U32).writeNative(addr + 52L, value.fsuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 56L, value.fsgid)
                    (PrimitiveLayouts.I32).writeNative(addr + 60L, value.exitCode)
                },
            )

        public fun typeLayout(): StructTypeLayout<PidfdInfo> = TYPE_LAYOUT
    }
}

// linux/uio.h
public open class DmabufCmsg(
    public var fragOffset: U64,
    public var fragSize: U32,
    public var fragToken: U32,
    public var dmabufId: U32,
    public var flags: U32,
) {
    public open fun clone(): DmabufCmsg = DmabufCmsg(fragOffset, fragSize, fragToken, dmabufId, flags)

    override fun toString(): String = "DmabufCmsg(fragOffset=$fragOffset, fragSize=$fragSize, fragToken=$fragToken, dmabufId=$dmabufId, flags=$flags)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DmabufCmsg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DmabufCmsg",
                    fields =
                        listOf(
                            FieldSpec("fragOffset", 8L, 8L),
                            FieldSpec("fragSize", 4L, 4L),
                            FieldSpec("fragToken", 4L, 4L),
                            FieldSpec("dmabufId", 4L, 4L),
                            FieldSpec("flags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DmabufCmsg(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.fragOffset)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.fragSize)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.fragToken)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.dmabufId)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.flags)
                },
            )

        public fun typeLayout(): StructTypeLayout<DmabufCmsg> = TYPE_LAYOUT
    }
}

public open class DmabufToken(
    public var tokenStart: U32,
    public var tokenCount: U32,
) {
    public open fun clone(): DmabufToken = DmabufToken(tokenStart, tokenCount)

    override fun toString(): String = "DmabufToken(tokenStart=$tokenStart, tokenCount=$tokenCount)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DmabufToken> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DmabufToken",
                    fields =
                        listOf(
                            FieldSpec("tokenStart", 4L, 4L),
                            FieldSpec("tokenCount", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DmabufToken(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.tokenStart)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.tokenCount)
                },
            )

        public fun typeLayout(): StructTypeLayout<DmabufToken> = TYPE_LAYOUT
    }
}

public open class SockaddrAlg(
    public var salgFamily: SaFamilyT,
    public var salgType: UByteArray,
    public var salgFeat: UInt,
    public var salgMask: UInt,
    public var salgName: UByteArray,
) {
    public open fun clone(): SockaddrAlg = SockaddrAlg(salgFamily, salgType, salgFeat, salgMask, salgName)

    override fun toString(): String = "SockaddrAlg(salgFamily=$salgFamily, salgType=$salgType, salgFeat=$salgFeat, salgMask=$salgMask, salgName=$salgName)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrAlg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrAlg",
                    fields =
                        listOf(
                            FieldSpec("salgFamily", 2L, 2L),
                            FieldSpec("salgType", 14L, 1L),
                            FieldSpec("salgFeat", 4L, 4L),
                            FieldSpec("salgMask", 4L, 4L),
                            FieldSpec("salgName", 64L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrAlg(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(14)).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveArrayLayouts.uByteArray(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.salgFamily)
                    (PrimitiveArrayLayouts.uByteArray(14)).writeNative(addr + 2L, value.salgType)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.salgFeat)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.salgMask)
                    (PrimitiveArrayLayouts.uByteArray(64)).writeNative(addr + 24L, value.salgName)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrAlg> = TYPE_LAYOUT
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

public open class PthreadMutexT(
    public var size: UByteArray,
) {
    public open fun clone(): PthreadMutexT = PthreadMutexT(size)

    override fun toString(): String = "PthreadMutexT(size=$size)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexT",
                    fields =
                        listOf(
                            FieldSpec("size", ((SIZEOF_PTHREAD_MUTEX_T).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexT(
                        (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_MUTEX_T)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_MUTEX_T)).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexT> = TYPE_LAYOUT
    }
}

public open class PthreadRwlockT(
    public var size: UByteArray,
) {
    public open fun clone(): PthreadRwlockT = PthreadRwlockT(size)

    override fun toString(): String = "PthreadRwlockT(size=$size)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockT",
                    fields =
                        listOf(
                            FieldSpec("size", ((SIZEOF_PTHREAD_RWLOCK_T).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockT(
                        (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_RWLOCK_T)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_RWLOCK_T)).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockT> = TYPE_LAYOUT
    }
}

public open class PthreadBarrierT(
    public var size: UByteArray,
) {
    public open fun clone(): PthreadBarrierT = PthreadBarrierT(size)

    override fun toString(): String = "PthreadBarrierT(size=$size)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadBarrierT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadBarrierT",
                    fields =
                        listOf(
                            FieldSpec("size", ((SIZEOF_PTHREAD_BARRIER_T).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadBarrierT(
                        (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_BARRIER_T)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_BARRIER_T)).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadBarrierT> = TYPE_LAYOUT
    }
}

public open class UinputSetup(
    public var id: InputId,
    public var name: UByteArray,
    public var ffEffectsMax: U32,
) {
    public open fun clone(): UinputSetup = UinputSetup(id, name, ffEffectsMax)

    override fun toString(): String = "UinputSetup(id=$id, name=$name, ffEffectsMax=$ffEffectsMax)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UinputSetup> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UinputSetup",
                    fields =
                        listOf(
                            FieldSpec("id", 8L, 2L),
                            FieldSpec("name", ((UINPUT_MAX_NAME_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("ffEffectsMax", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UinputSetup(
                        (InputId.typeLayout()).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(UINPUT_MAX_NAME_SIZE)).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ffEffectsMax")),
                    )
                },
                { addr, value ->
                    (InputId.typeLayout()).writeNative(addr, value.id)
                    (PrimitiveArrayLayouts.uByteArray(UINPUT_MAX_NAME_SIZE)).writeNative(addr + 8L, value.name)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ffEffectsMax"), value.ffEffectsMax)
                },
            )

        public fun typeLayout(): StructTypeLayout<UinputSetup> = TYPE_LAYOUT
    }
}

public open class UinputUserDev(
    public var name: UByteArray,
    public var id: InputId,
    public var ffEffectsMax: U32,
    public var absmax: IntArray,
    public var absmin: IntArray,
    public var absfuzz: IntArray,
    public var absflat: IntArray,
) {
    public open fun clone(): UinputUserDev = UinputUserDev(name, id, ffEffectsMax, absmax, absmin, absfuzz, absflat)

    override fun toString(): String = "UinputUserDev(name=$name, id=$id, ffEffectsMax=$ffEffectsMax, absmax=$absmax, absmin=$absmin, absfuzz=$absfuzz, absflat=$absflat)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UinputUserDev> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UinputUserDev",
                    fields =
                        listOf(
                            FieldSpec("name", ((UINPUT_MAX_NAME_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("id", 8L, 2L),
                            FieldSpec("ffEffectsMax", 4L, 4L),
                            FieldSpec("absmax", ((ABS_CNT).toLong() * (PrimitiveLayouts.I32).strideBytes), 4L),
                            FieldSpec("absmin", ((ABS_CNT).toLong() * (PrimitiveLayouts.I32).strideBytes), 4L),
                            FieldSpec("absfuzz", ((ABS_CNT).toLong() * (PrimitiveLayouts.I32).strideBytes), 4L),
                            FieldSpec("absflat", ((ABS_CNT).toLong() * (PrimitiveLayouts.I32).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UinputUserDev(
                        (PrimitiveArrayLayouts.uByteArray(UINPUT_MAX_NAME_SIZE)).readNative(addr),
                        (InputId.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("id")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ffEffectsMax")),
                        (PrimitiveArrayLayouts.intArray(ABS_CNT)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("absmax")),
                        (PrimitiveArrayLayouts.intArray(ABS_CNT)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("absmin")),
                        (PrimitiveArrayLayouts.intArray(ABS_CNT)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("absfuzz")),
                        (PrimitiveArrayLayouts.intArray(ABS_CNT)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("absflat")),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(UINPUT_MAX_NAME_SIZE)).writeNative(addr, value.name)
                    (InputId.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("id"), value.id)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ffEffectsMax"), value.ffEffectsMax)
                    (PrimitiveArrayLayouts.intArray(ABS_CNT)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("absmax"), value.absmax)
                    (PrimitiveArrayLayouts.intArray(ABS_CNT)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("absmin"), value.absmin)
                    (PrimitiveArrayLayouts.intArray(ABS_CNT)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("absfuzz"), value.absfuzz)
                    (PrimitiveArrayLayouts.intArray(ABS_CNT)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("absflat"), value.absflat)
                },
            )

        public fun typeLayout(): StructTypeLayout<UinputUserDev> = TYPE_LAYOUT
    }
}

// x32 compatibility
// See https://sourceware.org/bugzilla/showBug.cgi?id=21279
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

public open class HwtstampConfig(
    public var flags: CInt,
    public var txType: CInt,
    public var rxFilter: CInt,
) {
    public open fun clone(): HwtstampConfig = HwtstampConfig(flags, txType, rxFilter)

    override fun toString(): String = "HwtstampConfig(flags=$flags, txType=$txType, rxFilter=$rxFilter)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<HwtstampConfig> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "HwtstampConfig",
                    fields =
                        listOf(
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("txType", 4L, 4L),
                            FieldSpec("rxFilter", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    HwtstampConfig(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.flags)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.txType)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.rxFilter)
                },
            )

        public fun typeLayout(): StructTypeLayout<HwtstampConfig> = TYPE_LAYOUT
    }
}

public open class SchedAttr(
    public var size: U32,
    public var schedPolicy: U32,
    public var schedFlags: U64,
    public var schedNice: S32,
    public var schedPriority: U32,
    public var schedRuntime: U64,
    public var schedDeadline: U64,
    public var schedPeriod: U64,
) {
    public open fun clone(): SchedAttr = SchedAttr(size, schedPolicy, schedFlags, schedNice, schedPriority, schedRuntime, schedDeadline, schedPeriod)

    override fun toString(): String = "SchedAttr(size=$size, schedPolicy=$schedPolicy, schedFlags=$schedFlags, schedNice=$schedNice, schedPriority=$schedPriority, schedRuntime=$schedRuntime, schedDeadline=$schedDeadline, schedPeriod=$schedPeriod)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SchedAttr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SchedAttr",
                    fields =
                        listOf(
                            FieldSpec("size", 4L, 4L),
                            FieldSpec("schedPolicy", 4L, 4L),
                            FieldSpec("schedFlags", 8L, 8L),
                            FieldSpec("schedNice", 4L, 4L),
                            FieldSpec("schedPriority", 4L, 4L),
                            FieldSpec("schedRuntime", 8L, 8L),
                            FieldSpec("schedDeadline", 8L, 8L),
                            FieldSpec("schedPeriod", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SchedAttr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.size)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.schedPolicy)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.schedFlags)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.schedNice)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.schedPriority)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.schedRuntime)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.schedDeadline)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.schedPeriod)
                },
            )

        public fun typeLayout(): StructTypeLayout<SchedAttr> = TYPE_LAYOUT
    }
}

public open class IwThrspy(
    public var addr: Sockaddr,
    public var qual: IwQuality,
    public var low: IwQuality,
    public var high: IwQuality,
) {
    public open fun clone(): IwThrspy = IwThrspy(addr, qual, low, high)

    override fun toString(): String = "IwThrspy(addr=$addr, qual=$qual, low=$low, high=$high)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IwThrspy> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IwThrspy",
                    fields =
                        listOf(
                            FieldSpec("addr", Sockaddr.typeLayout().sizeBytes, Sockaddr.typeLayout().alignBytes),
                            FieldSpec("qual", 4L, 1L),
                            FieldSpec("low", 4L, 1L),
                            FieldSpec("high", 4L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IwThrspy(
                        (Sockaddr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("addr")),
                        (IwQuality.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("qual")),
                        (IwQuality.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("low")),
                        (IwQuality.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("high")),
                    )
                },
                { addr, value ->
                    (Sockaddr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("addr"), value.addr)
                    (IwQuality.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("qual"), value.qual)
                    (IwQuality.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("low"), value.low)
                    (IwQuality.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("high"), value.high)
                },
            )

        public fun typeLayout(): StructTypeLayout<IwThrspy> = TYPE_LAYOUT
    }
}

public open class IwMlme(
    public var cmd: U16,
    public var reasonCode: U16,
    public var addr: Sockaddr,
) {
    public open fun clone(): IwMlme = IwMlme(cmd, reasonCode, addr)

    override fun toString(): String = "IwMlme(cmd=$cmd, reasonCode=$reasonCode, addr=$addr)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IwMlme> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IwMlme",
                    fields =
                        listOf(
                            FieldSpec("cmd", 2L, 2L),
                            FieldSpec("reasonCode", 2L, 2L),
                            FieldSpec("addr", Sockaddr.typeLayout().sizeBytes, Sockaddr.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IwMlme(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (Sockaddr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("addr")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.cmd)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.reasonCode)
                    (Sockaddr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("addr"), value.addr)
                },
            )

        public fun typeLayout(): StructTypeLayout<IwMlme> = TYPE_LAYOUT
    }
}

public open class IwMichaelmicfailure(
    public var flags: U32,
    public var srcAddr: Sockaddr,
    public var tsc: UByteArray,
) {
    public open fun clone(): IwMichaelmicfailure = IwMichaelmicfailure(flags, srcAddr, tsc)

    override fun toString(): String = "IwMichaelmicfailure(flags=$flags, srcAddr=$srcAddr, tsc=$tsc)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IwMichaelmicfailure> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IwMichaelmicfailure",
                    fields =
                        listOf(
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("srcAddr", Sockaddr.typeLayout().sizeBytes, Sockaddr.typeLayout().alignBytes),
                            FieldSpec("tsc", ((IW_ENCODE_SEQ_MAX_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IwMichaelmicfailure(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (Sockaddr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("srcAddr")),
                        (PrimitiveArrayLayouts.uByteArray(IW_ENCODE_SEQ_MAX_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tsc")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.flags)
                    (Sockaddr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("srcAddr"), value.srcAddr)
                    (PrimitiveArrayLayouts.uByteArray(IW_ENCODE_SEQ_MAX_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tsc"), value.tsc)
                },
            )

        public fun typeLayout(): StructTypeLayout<IwMichaelmicfailure> = TYPE_LAYOUT
    }
}

/**
 * WARNING: The `PartialEq`, `Eq` and `Hash` implementations of this
 * type are unsound and will be removed in the future.
 */
public open class AfAlgIv(
    public var ivlen: UInt,
    public var iv: UByteArray,
) {
    public open fun clone(): AfAlgIv = AfAlgIv(ivlen, iv)

    override fun toString(): String = "AfAlgIv(ivlen=$ivlen, iv=$iv)"

    public open fun asSlice(): List<UByte> = linearSliceView(this.iv.asPtr(), this.ivlen.toInt(), PrimitiveLayouts.U8)

    public open fun eq(other: AfAlgIv): Boolean = this.asSlice() == other.asSlice()

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.asSlice()).hashCode()
        return state
    }

    override fun equals(other: Any?): Boolean =
        when (other) {
            is AfAlgIv -> this.eq(other)
            else -> false
        }

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<AfAlgIv> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "AfAlgIv",
                    fields =
                        listOf(
                            FieldSpec("ivlen", 4L, 4L),
                            FieldSpec("iv", 0L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    AfAlgIv(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(0)).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.ivlen)
                    (PrimitiveArrayLayouts.uByteArray(0)).writeNative(addr + 4L, value.iv)
                },
            )

        public fun typeLayout(): StructTypeLayout<AfAlgIv> = TYPE_LAYOUT
    }
}

public open class TpacketReqU(
    public var req: TpacketReq? = null,
    public var req3: TpacketReq3? = null,
) {
    public open fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "tpacket_req_u").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public companion object {
        public fun typeLayout(): TypeLayout<TpacketReqU> =
            object : TypeLayout<TpacketReqU> {
                override val alignBytes: Long = listOf((TpacketReq.typeLayout()).alignBytes, (TpacketReq3.typeLayout()).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((TpacketReq.typeLayout()).sizeBytes, (TpacketReq3.typeLayout()).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): TpacketReqU =
                    TpacketReqU(req = (TpacketReq.typeLayout()).readNative(addr), req3 = (TpacketReq3.typeLayout()).readNative(addr))
                override fun writeNative(addr: Long, value: TpacketReqU) {
                    value.req?.let { (TpacketReq.typeLayout()).writeNative(addr, it) }
                    value.req3?.let { (TpacketReq3.typeLayout()).writeNative(addr, it) }
                }
            }
    }
}

public open class TpacketBdHeaderU(
    public var bh1: TpacketHdrV1? = null,
) {
    public open fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "tpacket_bd_header_u").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public companion object {
        public fun typeLayout(): TypeLayout<TpacketBdHeaderU> =
            object : TypeLayout<TpacketBdHeaderU> {
                override val alignBytes: Long = listOf((TpacketHdrV1.typeLayout()).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((TpacketHdrV1.typeLayout()).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): TpacketBdHeaderU =
                    TpacketBdHeaderU(bh1 = (TpacketHdrV1.typeLayout()).readNative(addr))
                override fun writeNative(addr: Long, value: TpacketBdHeaderU) {
                    value.bh1?.let { (TpacketHdrV1.typeLayout()).writeNative(addr, it) }
                }
            }
    }
}

public open class TpacketBlockDesc(
    public var version: U32,
    public var offsetToPriv: U32,
    public var hdr: TpacketBdHeaderU,
) {
    public open fun clone(): TpacketBlockDesc = TpacketBlockDesc(version, offsetToPriv, hdr)

    override fun toString(): String = "TpacketBlockDesc(version=$version, offsetToPriv=$offsetToPriv, hdr=$hdr)"

    public companion object
}

// linux/netTstamp.h
public open class SockTxtime(
    public var clockid: ClockidT,
    public var flags: U32,
) {
    public open fun clone(): SockTxtime = SockTxtime(clockid, flags)

    override fun toString(): String = "SockTxtime(clockid=$clockid, flags=$flags)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockTxtime> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockTxtime",
                    fields =
                        listOf(
                            FieldSpec("clockid", 4L, 4L),
                            FieldSpec("flags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockTxtime(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.clockid)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.flags)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockTxtime> = TYPE_LAYOUT
    }
}

// linux/wireless.h
public open class IwreqData(
    public var name: UByteArray? = null,
    public var essid: IwPoint? = null,
    public var nwid: IwParam? = null,
    public var freq: IwFreq? = null,
    public var sens: IwParam? = null,
    public var bitrate: IwParam? = null,
    public var txpower: IwParam? = null,
    public var rts: IwParam? = null,
    public var frag: IwParam? = null,
    public var mode: U32? = null,
    public var retry: IwParam? = null,
    public var encoding: IwPoint? = null,
    public var power: IwParam? = null,
    public var qual: IwQuality? = null,
    public var apAddr: Sockaddr? = null,
    public var addr: Sockaddr? = null,
    public var param: IwParam? = null,
    public var data: IwPoint? = null,
) {
    public open fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "iwreq_data").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public companion object {
        public fun typeLayout(): TypeLayout<IwreqData> =
            object : TypeLayout<IwreqData> {
                override val alignBytes: Long = listOf((PrimitiveArrayLayouts.uByteArray((IFNAMSIZ).toInt())).alignBytes, (IwPoint.typeLayout()).alignBytes, (IwParam.typeLayout()).alignBytes, (IwFreq.typeLayout()).alignBytes, (IwParam.typeLayout()).alignBytes, (IwParam.typeLayout()).alignBytes, (IwParam.typeLayout()).alignBytes, (IwParam.typeLayout()).alignBytes, (IwParam.typeLayout()).alignBytes, (PrimitiveLayouts.U32).alignBytes, (IwParam.typeLayout()).alignBytes, (IwPoint.typeLayout()).alignBytes, (IwParam.typeLayout()).alignBytes, (IwQuality.typeLayout()).alignBytes, (Sockaddr.typeLayout()).alignBytes, (Sockaddr.typeLayout()).alignBytes, (IwParam.typeLayout()).alignBytes, (IwPoint.typeLayout()).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveArrayLayouts.uByteArray((IFNAMSIZ).toInt())).sizeBytes, (IwPoint.typeLayout()).sizeBytes, (IwParam.typeLayout()).sizeBytes, (IwFreq.typeLayout()).sizeBytes, (IwParam.typeLayout()).sizeBytes, (IwParam.typeLayout()).sizeBytes, (IwParam.typeLayout()).sizeBytes, (IwParam.typeLayout()).sizeBytes, (IwParam.typeLayout()).sizeBytes, (PrimitiveLayouts.U32).sizeBytes, (IwParam.typeLayout()).sizeBytes, (IwPoint.typeLayout()).sizeBytes, (IwParam.typeLayout()).sizeBytes, (IwQuality.typeLayout()).sizeBytes, (Sockaddr.typeLayout()).sizeBytes, (Sockaddr.typeLayout()).sizeBytes, (IwParam.typeLayout()).sizeBytes, (IwPoint.typeLayout()).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): IwreqData =
                    IwreqData(name = (PrimitiveArrayLayouts.uByteArray((IFNAMSIZ).toInt())).readNative(addr), essid = (IwPoint.typeLayout()).readNative(addr), nwid = (IwParam.typeLayout()).readNative(addr), freq = (IwFreq.typeLayout()).readNative(addr), sens = (IwParam.typeLayout()).readNative(addr), bitrate = (IwParam.typeLayout()).readNative(addr), txpower = (IwParam.typeLayout()).readNative(addr), rts = (IwParam.typeLayout()).readNative(addr), frag = (IwParam.typeLayout()).readNative(addr), mode = (PrimitiveLayouts.U32).readNative(addr), retry = (IwParam.typeLayout()).readNative(addr), encoding = (IwPoint.typeLayout()).readNative(addr), power = (IwParam.typeLayout()).readNative(addr), qual = (IwQuality.typeLayout()).readNative(addr), apAddr = (Sockaddr.typeLayout()).readNative(addr), addr = (Sockaddr.typeLayout()).readNative(addr), param = (IwParam.typeLayout()).readNative(addr), data = (IwPoint.typeLayout()).readNative(addr))
                override fun writeNative(addr: Long, value: IwreqData) {
                    value.name?.let { (PrimitiveArrayLayouts.uByteArray((IFNAMSIZ).toInt())).writeNative(addr, it) }
                    value.essid?.let { (IwPoint.typeLayout()).writeNative(addr, it) }
                    value.nwid?.let { (IwParam.typeLayout()).writeNative(addr, it) }
                    value.freq?.let { (IwFreq.typeLayout()).writeNative(addr, it) }
                    value.sens?.let { (IwParam.typeLayout()).writeNative(addr, it) }
                    value.bitrate?.let { (IwParam.typeLayout()).writeNative(addr, it) }
                    value.txpower?.let { (IwParam.typeLayout()).writeNative(addr, it) }
                    value.rts?.let { (IwParam.typeLayout()).writeNative(addr, it) }
                    value.frag?.let { (IwParam.typeLayout()).writeNative(addr, it) }
                    value.mode?.let { (PrimitiveLayouts.U32).writeNative(addr, it) }
                    value.retry?.let { (IwParam.typeLayout()).writeNative(addr, it) }
                    value.encoding?.let { (IwPoint.typeLayout()).writeNative(addr, it) }
                    value.power?.let { (IwParam.typeLayout()).writeNative(addr, it) }
                    value.qual?.let { (IwQuality.typeLayout()).writeNative(addr, it) }
                    value.apAddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.addr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.param?.let { (IwParam.typeLayout()).writeNative(addr, it) }
                    value.data?.let { (IwPoint.typeLayout()).writeNative(addr, it) }
                }
            }
    }
}

public open class IwEvent(
    public var len: U16,
    public var cmd: U16,
    public var u: IwreqData,
) {
    public open fun clone(): IwEvent = IwEvent(len, cmd, u)

    override fun toString(): String = "IwEvent(len=$len, cmd=$cmd, u=$u)"

    public companion object
}

public open class CAnonymousIwreq(
    public var ifrnName: UByteArray? = null,
) {
    public open fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__c_anonymous_iwreq").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public companion object {
        public fun typeLayout(): TypeLayout<CAnonymousIwreq> =
            object : TypeLayout<CAnonymousIwreq> {
                override val alignBytes: Long = listOf((PrimitiveArrayLayouts.uByteArray((IFNAMSIZ).toInt())).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveArrayLayouts.uByteArray((IFNAMSIZ).toInt())).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousIwreq =
                    CAnonymousIwreq(ifrnName = (PrimitiveArrayLayouts.uByteArray((IFNAMSIZ).toInt())).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousIwreq) {
                    value.ifrnName?.let { (PrimitiveArrayLayouts.uByteArray((IFNAMSIZ).toInt())).writeNative(addr, it) }
                }
            }
    }
}

public open class Iwreq(
    public var ifrIfrn: CAnonymousIwreq,
    public var u: IwreqData,
) {
    public open fun clone(): Iwreq = Iwreq(ifrIfrn, u)

    override fun toString(): String = "Iwreq(ifrIfrn=$ifrIfrn, u=$u)"

    public companion object
}

// linux/ptpClock.h
public open class CAnonymousPtpPeroutRequest1(
    public var start: PtpClockTime? = null,
    public var phase: PtpClockTime? = null,
) {
    public open fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__c_anonymous_ptp_perout_request_1").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public companion object {
        public fun typeLayout(): TypeLayout<CAnonymousPtpPeroutRequest1> =
            object : TypeLayout<CAnonymousPtpPeroutRequest1> {
                override val alignBytes: Long = listOf((PtpClockTime.typeLayout()).alignBytes, (PtpClockTime.typeLayout()).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PtpClockTime.typeLayout()).sizeBytes, (PtpClockTime.typeLayout()).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousPtpPeroutRequest1 =
                    CAnonymousPtpPeroutRequest1(start = (PtpClockTime.typeLayout()).readNative(addr), phase = (PtpClockTime.typeLayout()).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousPtpPeroutRequest1) {
                    value.start?.let { (PtpClockTime.typeLayout()).writeNative(addr, it) }
                    value.phase?.let { (PtpClockTime.typeLayout()).writeNative(addr, it) }
                }
            }
    }
}

public open class CAnonymousPtpPeroutRequest2(
    public var on: PtpClockTime? = null,
    public var rsv: UIntArray? = null,
) {
    public open fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__c_anonymous_ptp_perout_request_2").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public companion object {
        public fun typeLayout(): TypeLayout<CAnonymousPtpPeroutRequest2> =
            object : TypeLayout<CAnonymousPtpPeroutRequest2> {
                override val alignBytes: Long = listOf((PtpClockTime.typeLayout()).alignBytes, (PrimitiveArrayLayouts.uIntArray(4)).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PtpClockTime.typeLayout()).sizeBytes, (PrimitiveArrayLayouts.uIntArray(4)).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousPtpPeroutRequest2 =
                    CAnonymousPtpPeroutRequest2(on = (PtpClockTime.typeLayout()).readNative(addr), rsv = (PrimitiveArrayLayouts.uIntArray(4)).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousPtpPeroutRequest2) {
                    value.on?.let { (PtpClockTime.typeLayout()).writeNative(addr, it) }
                    value.rsv?.let { (PrimitiveArrayLayouts.uIntArray(4)).writeNative(addr, it) }
                }
            }
    }
}

public open class PtpPeroutRequest(
    public var anonymous1: CAnonymousPtpPeroutRequest1,
    public var period: PtpClockTime,
    public var index: CUint,
    public var flags: CUint,
    public var anonymous2: CAnonymousPtpPeroutRequest2,
) {
    public open fun clone(): PtpPeroutRequest = PtpPeroutRequest(anonymous1, period, index, flags, anonymous2)

    override fun toString(): String = "PtpPeroutRequest(anonymous1=$anonymous1, period=$period, index=$index, flags=$flags, anonymous2=$anonymous2)"

    public companion object
}

// linux/ifXdp.h
public open class XskTxMetadata(
    public var flags: U64,
    public var xskTxMetadataUnion: CAnonymousXskTxMetadataUnion,
) {
    public open fun clone(): XskTxMetadata = XskTxMetadata(flags, xskTxMetadataUnion)

    override fun toString(): String = "XskTxMetadata(flags=$flags, xskTxMetadataUnion=$xskTxMetadataUnion)"

    public companion object
}

public open class CAnonymousXskTxMetadataUnion(
    public var request: XskTxMetadataRequest? = null,
    public var completion: XskTxMetadataCompletion? = null,
) {
    public open fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__c_anonymous_xsk_tx_metadata_union").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public companion object {
        public fun typeLayout(): TypeLayout<CAnonymousXskTxMetadataUnion> =
            object : TypeLayout<CAnonymousXskTxMetadataUnion> {
                override val alignBytes: Long = listOf((XskTxMetadataRequest.typeLayout()).alignBytes, (XskTxMetadataCompletion.typeLayout()).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((XskTxMetadataRequest.typeLayout()).sizeBytes, (XskTxMetadataCompletion.typeLayout()).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousXskTxMetadataUnion =
                    CAnonymousXskTxMetadataUnion(request = (XskTxMetadataRequest.typeLayout()).readNative(addr), completion = (XskTxMetadataCompletion.typeLayout()).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousXskTxMetadataUnion) {
                    value.request?.let { (XskTxMetadataRequest.typeLayout()).writeNative(addr, it) }
                    value.completion?.let { (XskTxMetadataCompletion.typeLayout()).writeNative(addr, it) }
                }
            }
    }
}
