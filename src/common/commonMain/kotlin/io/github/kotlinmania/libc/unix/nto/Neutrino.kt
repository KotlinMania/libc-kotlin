// port-lint: source unix/nto/neutrino.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.nto

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public fun interface NeutrinoFnCallback {
    public operator fun invoke(value: CInt)
}

public typealias NtoJobT = SyncT

public open class SyspageEntryInfo(
    public var entryOff: UShort,
    public var entrySize: UShort,
) {
    public open fun clone(): SyspageEntryInfo = SyspageEntryInfo(entryOff, entrySize)

    override fun toString(): String = "syspage_entry_info { entry_off: $entryOff, entry_size: $entrySize }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SyspageEntryInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SyspageEntryInfo",
                    fields =
                        listOf(
                            FieldSpec("entryOff", 2L, 2L),
                            FieldSpec("entrySize", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SyspageEntryInfo(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.entryOff)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.entrySize)
                },
            )

        public fun typeLayout(): StructTypeLayout<SyspageEntryInfo> = TYPE_LAYOUT
    }
}

public open class SyspageArrayInfo(
    public var entryOff: UShort,
    public var entrySize: UShort,
    public var elementSize: UShort,
) {
    public open fun clone(): SyspageArrayInfo = SyspageArrayInfo(entryOff, entrySize, elementSize)

    override fun toString(): String = "syspage_array_info { entry_off: $entryOff, entry_size: $entrySize, element_size: $elementSize }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SyspageArrayInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SyspageArrayInfo",
                    fields =
                        listOf(
                            FieldSpec("entryOff", 2L, 2L),
                            FieldSpec("entrySize", 2L, 2L),
                            FieldSpec("elementSize", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SyspageArrayInfo(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.entryOff)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.entrySize)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.elementSize)
                },
            )

        public fun typeLayout(): StructTypeLayout<SyspageArrayInfo> = TYPE_LAYOUT
    }
}

public open class Intrspin(
    public var value: CUint,
) {
    public open fun clone(): Intrspin = Intrspin(value)

    override fun toString(): String = "intrspin { value: $value }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Intrspin> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Intrspin",
                    fields =
                        listOf(
                            FieldSpec("value", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Intrspin(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<Intrspin> = TYPE_LAYOUT
    }
}

public open class IovT internal constructor(
    iovBaseCtorArg: MutPtr,
    // union
    public var iovLen: SizeT,
) {
    public var iovBase: MutPtr = iovBaseCtorArg
        internal set

    public open fun clone(): IovT = IovT(iovBase, iovLen)

    override fun toString(): String = "iov_t { iov_base: $iovBase, iov_len: $iovLen }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IovT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IovT",
                    fields =
                        listOf(
                            FieldSpec("iovBase", 8L, 8L),
                            FieldSpec("iovLen", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IovT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("iovLen")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.iovBase)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("iovLen"), value.iovLen)
                },
            )

        public fun typeLayout(): StructTypeLayout<IovT> = TYPE_LAYOUT

        public operator fun invoke(
            iovBase: MutPtr,
            iovLen: SizeT,
        ): IovT =
            IovT(
                iovBaseCtorArg = iovBase,
                iovLen = iovLen,
            )
    }
}

public open class Itimer(
    public var nsec: ULong,
    public var intervalNsec: ULong,
) {
    public open fun clone(): Itimer = Itimer(nsec, intervalNsec)

    override fun toString(): String = "_itimer { nsec: $nsec, interval_nsec: $intervalNsec }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Itimer> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Itimer",
                    fields =
                        listOf(
                            FieldSpec("nsec", 8L, 8L),
                            FieldSpec("intervalNsec", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Itimer(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.nsec)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.intervalNsec)
                },
            )

        public fun typeLayout(): StructTypeLayout<Itimer> = TYPE_LAYOUT
    }
}

public open class MsgInfo64(
    public var nd: UInt,
    public var srcnd: UInt,
    public var pid: PidT,
    public var tid: Int,
    public var chid: Int,
    public var scoid: Int,
    public var coid: Int,
    public var priority: Short,
    public var flags: Short,
    public var msglen: Isize,
    public var srcmsglen: Isize,
    public var dstmsglen: Isize,
    public var typeId: UInt,
    public var reserved: UInt,
) {
    public open fun clone(): MsgInfo64 = MsgInfo64(nd, srcnd, pid, tid, chid, scoid, coid, priority, flags, msglen, srcmsglen, dstmsglen, typeId, reserved)

    override fun toString(): String = "_msg_info64 { nd: $nd, srcnd: $srcnd, pid: $pid, tid: $tid, chid: $chid, scoid: $scoid, coid: $coid, priority: $priority, flags: $flags, msglen: $msglen, srcmsglen: $srcmsglen, dstmsglen: $dstmsglen, type_id: $typeId, reserved: $reserved }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MsgInfo64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MsgInfo64",
                    fields =
                        listOf(
                            FieldSpec("nd", 4L, 4L),
                            FieldSpec("srcnd", 4L, 4L),
                            FieldSpec("pid", 4L, 4L),
                            FieldSpec("tid", 4L, 4L),
                            FieldSpec("chid", 4L, 4L),
                            FieldSpec("scoid", 4L, 4L),
                            FieldSpec("coid", 4L, 4L),
                            FieldSpec("priority", 2L, 2L),
                            FieldSpec("flags", 2L, 2L),
                            FieldSpec("msglen", PrimitiveLayouts.ISIZE.sizeBytes, PrimitiveLayouts.ISIZE.alignBytes),
                            FieldSpec("srcmsglen", PrimitiveLayouts.ISIZE.sizeBytes, PrimitiveLayouts.ISIZE.alignBytes),
                            FieldSpec("dstmsglen", PrimitiveLayouts.ISIZE.sizeBytes, PrimitiveLayouts.ISIZE.alignBytes),
                            FieldSpec("typeId", 4L, 4L),
                            FieldSpec("reserved", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MsgInfo64(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.I16).readNative(addr + 28L),
                        (PrimitiveLayouts.I16).readNative(addr + 30L),
                        (PrimitiveLayouts.ISIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msglen")),
                        (PrimitiveLayouts.ISIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("srcmsglen")),
                        (PrimitiveLayouts.ISIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dstmsglen")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("typeId")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.nd)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.srcnd)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.pid)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.tid)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.chid)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.scoid)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.coid)
                    (PrimitiveLayouts.I16).writeNative(addr + 28L, value.priority)
                    (PrimitiveLayouts.I16).writeNative(addr + 30L, value.flags)
                    (PrimitiveLayouts.ISIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msglen"), value.msglen)
                    (PrimitiveLayouts.ISIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("srcmsglen"), value.srcmsglen)
                    (PrimitiveLayouts.ISIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dstmsglen"), value.dstmsglen)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("typeId"), value.typeId)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<MsgInfo64> = TYPE_LAYOUT
    }
}

public open class CredInfo(
    public var ruid: UidT,
    public var euid: UidT,
    public var suid: UidT,
    public var rgid: GidT,
    public var egid: GidT,
    public var sgid: GidT,
    public var ngroups: UInt,
    public var grouplist: UIntArray,
) {
    public open fun clone(): CredInfo = CredInfo(ruid, euid, suid, rgid, egid, sgid, ngroups, grouplist.copyOf())

    override fun toString(): String = "_cred_info { ruid: $ruid, euid: $euid, suid: $suid, rgid: $rgid, egid: $egid, sgid: $sgid, ngroups: $ngroups, grouplist: ${grouplist.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CredInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CredInfo",
                    fields =
                        listOf(
                            FieldSpec("ruid", 4L, 4L),
                            FieldSpec("euid", 4L, 4L),
                            FieldSpec("suid", 4L, 4L),
                            FieldSpec("rgid", 4L, 4L),
                            FieldSpec("egid", 4L, 4L),
                            FieldSpec("sgid", 4L, 4L),
                            FieldSpec("ngroups", 4L, 4L),
                            FieldSpec("grouplist", 32L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CredInfo(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveArrayLayouts.uIntArray(8)).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.ruid)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.euid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.suid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.rgid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.egid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.sgid)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.ngroups)
                    (PrimitiveArrayLayouts.uIntArray(8)).writeNative(addr + 28L, value.grouplist)
                },
            )

        public fun typeLayout(): StructTypeLayout<CredInfo> = TYPE_LAYOUT
    }
}

public open class ClientInfo(
    public var nd: UInt,
    public var pid: PidT,
    public var sid: PidT,
    public var flags: UInt,
    public var cred: CredInfo,
) {
    public open fun clone(): ClientInfo = ClientInfo(nd, pid, sid, flags, cred)

    override fun toString(): String = "_client_info { nd: $nd, pid: $pid, sid: $sid, flags: $flags, cred: $cred }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ClientInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ClientInfo",
                    fields =
                        listOf(
                            FieldSpec("nd", 4L, 4L),
                            FieldSpec("pid", 4L, 4L),
                            FieldSpec("sid", 4L, 4L),
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("cred", 60L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ClientInfo(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (CredInfo.typeLayout()).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.nd)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.pid)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.sid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.flags)
                    (CredInfo.typeLayout()).writeNative(addr + 16L, value.cred)
                },
            )

        public fun typeLayout(): StructTypeLayout<ClientInfo> = TYPE_LAYOUT
    }
}

public open class ClientAble(
    public var ability: UInt,
    public var flags: UInt,
    public var rangeLo: ULong,
    public var rangeHi: ULong,
) {
    public open fun clone(): ClientAble = ClientAble(ability, flags, rangeLo, rangeHi)

    override fun toString(): String = "_client_able { ability: $ability, flags: $flags, range_lo: $rangeLo, range_hi: $rangeHi }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ClientAble> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ClientAble",
                    fields =
                        listOf(
                            FieldSpec("ability", 4L, 4L),
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("rangeLo", 8L, 8L),
                            FieldSpec("rangeHi", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ClientAble(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.ability)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.flags)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.rangeLo)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.rangeHi)
                },
            )

        public fun typeLayout(): StructTypeLayout<ClientAble> = TYPE_LAYOUT
    }
}

public open class NtoChannelConfig(
    public var event: Sigevent,
    public var numPulses: CUint,
    public var rearmThreshold: CUint,
    public var options: CUint,
    public var reserved: MutableList<CUint>,
) {
    public open fun clone(): NtoChannelConfig = NtoChannelConfig(event, numPulses, rearmThreshold, options, reserved.toMutableList())

    override fun toString(): String = "nto_channel_config { event: $event, num_pulses: $numPulses, rearm_threshold: $rearmThreshold, options: $options, reserved: $reserved }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<NtoChannelConfig> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "NtoChannelConfig",
                    fields =
                        listOf(
                            FieldSpec("event", Sigevent.typeLayout().sizeBytes, Sigevent.typeLayout().alignBytes),
                            FieldSpec("numPulses", 4L, 4L),
                            FieldSpec("rearmThreshold", 4L, 4L),
                            FieldSpec("options", 4L, 4L),
                            FieldSpec("reserved", 12L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    NtoChannelConfig(
                        (Sigevent.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("event")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numPulses")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rearmThreshold")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("options")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 3)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")).toMutableList(),
                    )
                },
                { addr, value ->
                    (Sigevent.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("event"), value.event)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numPulses"), value.numPulses)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rearmThreshold"), value.rearmThreshold)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("options"), value.options)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 3)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<NtoChannelConfig> = TYPE_LAYOUT
    }
}

// Note: The following structures are defined in a header file which doesn't
// appear as part of the default headers found in a standard installation
// of Neutrino 7.1 SDP.  Commented out for now.
// pub struct _asyncmsg_put_header (
// pub err: cInt,
// pub iov: *mut iovT,
// pub parts: cInt,
// pub handle: cUint,
// pub cb: Option<
// unchecked extern "C" fn(
// err: cInt,
// buf: *mut cVoid,
// handle: cUint,
// ) -> cInt>,
// pub putHdrFlags: cUint,
// )
// pub struct _asyncmsg_connection_attr (
// pub callBack: Option<
// unchecked extern "C" fn(
// err: cInt,
// buff: *mut cVoid,
// handle: cUint,
// ) -> cInt>,
// pub bufferSize: sizeT,
// pub maxNumBuffer: cUint,
// pub triggerNumMsg: cUint,
// pub triggerTime: itimer,
// reserve: Padding<cUint>,
// )
// pub struct _asyncmsg_connection_descriptor (
// pub flags: cUint,
// pub sendqSize: cUint,
// pub sendqHead: cUint,
// pub sendqTail: cUint,
// pub sendqFree: cUint,
// pub err: cInt,
// pub ev: sigevent,
// pub numCurmsg: cUint,
// pub ttimer: timerT,
// pub blockCon: pthreadCondT,
// pub mu: pthreadMutexT,
// reserved: Padding<cUint>,
// pub attr: asyncmsgConnectionAttr,
// reserves: Padding<[cUint; 3]>,
// pub sendq: [asyncmsgPutHeader; 1], // flexarray
// )
public open class CAnonymousStructEv(
    public var event: Sigevent,
    public var coid: CInt,
) {
    public open fun clone(): CAnonymousStructEv = CAnonymousStructEv(event, coid)

    override fun toString(): String = "__c_anonymous_struct_ev { event: $event, coid: $coid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousStructEv> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousStructEv",
                    fields =
                        listOf(
                            FieldSpec("event", Sigevent.typeLayout().sizeBytes, Sigevent.typeLayout().alignBytes),
                            FieldSpec("coid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousStructEv(
                        (Sigevent.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("event")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("coid")),
                    )
                },
                { addr, value ->
                    (Sigevent.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("event"), value.event)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("coid"), value.coid)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousStructEv> = TYPE_LAYOUT
    }
}

public open class ChannelConnectAttr(
    // union
    public var ev: CAnonymousStructEv,
) {
    public open fun clone(): ChannelConnectAttr = ChannelConnectAttr(ev)

    override fun toString(): String = "_channel_connect_attr { ev: $ev }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ChannelConnectAttr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ChannelConnectAttr",
                    fields =
                        listOf(
                            FieldSpec("ev", CAnonymousStructEv.typeLayout().sizeBytes, CAnonymousStructEv.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ChannelConnectAttr(
                        (CAnonymousStructEv.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ev")),
                    )
                },
                { addr, value ->
                    (CAnonymousStructEv.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ev"), value.ev)
                },
            )

        public fun typeLayout(): StructTypeLayout<ChannelConnectAttr> = TYPE_LAYOUT
    }
}

public open class SighandlerInfo internal constructor(
    public var siginfo: SiginfoT,
    public var handler: CFnPtr?,
    contextCtorArg: MutPtr,
) {
    public var context: MutPtr = contextCtorArg
        internal set

    public open fun clone(): SighandlerInfo = SighandlerInfo(siginfo, handler, context)

    override fun toString(): String = "_sighandler_info { siginfo: $siginfo, handler: ${handler?.let { "Some($it)" } ?: "None"}, context: $context }"

    public companion object {
        public operator fun invoke(
            siginfo: SiginfoT,
            handler: CFnPtr?,
            context: MutPtr,
        ): SighandlerInfo =
            SighandlerInfo(
                siginfo = siginfo,
                handler = handler,
                contextCtorArg = context,
            )
    }
}

public open class CAnonymousStructTime(
    public var length: CUint,
    public var scale: CUint,
) {
    public open fun clone(): CAnonymousStructTime = CAnonymousStructTime(length, scale)

    override fun toString(): String = "__c_anonymous_struct_time { length: $length, scale: $scale }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousStructTime> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousStructTime",
                    fields =
                        listOf(
                            FieldSpec("length", 4L, 4L),
                            FieldSpec("scale", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousStructTime(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.length)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.scale)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousStructTime> = TYPE_LAYOUT
    }
}

public open class IdleHook internal constructor(
    public var hookSize: CUint,
    public var cmd: CUint,
    public var mode: CUint,
    public var latency: CUint,
    public var nextFire: ULong,
    public var currTime: ULong,
    public var todAdjust: ULong,
    public var resp: CUint,
    public var time: CAnonymousStructTime,
    public var trigger: Sigevent,
    intrsCtorArg: MutPtr,
    public var blockStackSize: CUint,
) {
    public var intrs: MutPtr = intrsCtorArg
        internal set

    public open fun clone(): IdleHook = IdleHook(hookSize, cmd, mode, latency, nextFire, currTime, todAdjust, resp, time, trigger, intrs, blockStackSize)

    override fun toString(): String = "_idle_hook { hook_size: $hookSize, cmd: $cmd, mode: $mode, latency: $latency, next_fire: $nextFire, curr_time: $currTime, tod_adjust: $todAdjust, resp: $resp, time: $time, trigger: $trigger, intrs: $intrs, block_stack_size: $blockStackSize }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IdleHook> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IdleHook",
                    fields =
                        listOf(
                            FieldSpec("hookSize", 4L, 4L),
                            FieldSpec("cmd", 4L, 4L),
                            FieldSpec("mode", 4L, 4L),
                            FieldSpec("latency", 4L, 4L),
                            FieldSpec("nextFire", 8L, 8L),
                            FieldSpec("currTime", 8L, 8L),
                            FieldSpec("todAdjust", 8L, 8L),
                            FieldSpec("resp", 4L, 4L),
                            FieldSpec("time", 8L, 4L),
                            FieldSpec("trigger", Sigevent.typeLayout().sizeBytes, Sigevent.typeLayout().alignBytes),
                            FieldSpec("intrs", 8L, 8L),
                            FieldSpec("blockStackSize", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IdleHook(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 12L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 40L),
                        (CAnonymousStructTime.typeLayout()).readNative(addr + 44L),
                        (Sigevent.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("trigger")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("intrs")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("blockStackSize")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.hookSize)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.cmd)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.mode)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 12L, value.latency)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.nextFire)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.currTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.todAdjust)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 40L, value.resp)
                    (CAnonymousStructTime.typeLayout()).writeNative(addr + 44L, value.time)
                    (Sigevent.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("trigger"), value.trigger)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("intrs"), value.intrs)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("blockStackSize"), value.blockStackSize)
                },
            )

        public fun typeLayout(): StructTypeLayout<IdleHook> = TYPE_LAYOUT

        public operator fun invoke(
            hookSize: CUint,
            cmd: CUint,
            mode: CUint,
            latency: CUint,
            nextFire: ULong,
            currTime: ULong,
            todAdjust: ULong,
            resp: CUint,
            time: CAnonymousStructTime,
            trigger: Sigevent,
            intrs: MutPtr,
            blockStackSize: CUint,
        ): IdleHook =
            IdleHook(
                hookSize = hookSize,
                cmd = cmd,
                mode = mode,
                latency = latency,
                nextFire = nextFire,
                currTime = currTime,
                todAdjust = todAdjust,
                resp = resp,
                time = time,
                trigger = trigger,
                intrsCtorArg = intrs,
                blockStackSize = blockStackSize,
            )
    }
}

public open class Clockadjust(
    public var tickCount: UInt,
    public var tickNsecInc: Int,
) {
    public open fun clone(): Clockadjust = Clockadjust(tickCount, tickNsecInc)

    override fun toString(): String = "_clockadjust { tick_count: $tickCount, tick_nsec_inc: $tickNsecInc }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Clockadjust> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Clockadjust",
                    fields =
                        listOf(
                            FieldSpec("tickCount", 4L, 4L),
                            FieldSpec("tickNsecInc", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Clockadjust(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.tickCount)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.tickNsecInc)
                },
            )

        public fun typeLayout(): StructTypeLayout<Clockadjust> = TYPE_LAYOUT
    }
}

public open class QtimeEntry(
    public var cyclesPerSec: ULong,
    public var nsecTodAdjust: ULong,
    // volatile
    public var nsec: ULong,
    // volatile
    public var nsecInc: UInt,
    public var bootTime: UInt,
    public var adjust: Clockadjust,
    public var timerRate: UInt,
    public var timerScale: Int,
    public var timerLoad: UInt,
    public var intr: Int,
    public var epoch: UInt,
    public var flags: UInt,
    public var rrIntervalMul: UInt,
    public var timerLoadHi: UInt,
    public var nsecStable: ULong,
    // volatile
    public var timerLoadMax: ULong,
    public var timerProgTime: UInt,
    public var spare: UIntArray,
) {
    public open fun clone(): QtimeEntry = QtimeEntry(cyclesPerSec, nsecTodAdjust, nsec, nsecInc, bootTime, adjust, timerRate, timerScale, timerLoad, intr, epoch, flags, rrIntervalMul, timerLoadHi, nsecStable, timerLoadMax, timerProgTime, spare.copyOf())

    override fun toString(): String = "qtime_entry { cycles_per_sec: $cyclesPerSec, nsec_tod_adjust: $nsecTodAdjust, nsec: $nsec, nsec_inc: $nsecInc, boot_time: $bootTime, adjust: $adjust, timer_rate: $timerRate, timer_scale: $timerScale, timer_load: $timerLoad, intr: $intr, epoch: $epoch, flags: $flags, rr_interval_mul: $rrIntervalMul, timer_load_hi: $timerLoadHi, nsec_stable: $nsecStable, timer_load_max: $timerLoadMax, timer_prog_time: $timerProgTime, spare: ${spare.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<QtimeEntry> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "QtimeEntry",
                    fields =
                        listOf(
                            FieldSpec("cyclesPerSec", 8L, 8L),
                            FieldSpec("nsecTodAdjust", 8L, 8L),
                            FieldSpec("nsec", 8L, 8L),
                            FieldSpec("nsecInc", 4L, 4L),
                            FieldSpec("bootTime", 4L, 4L),
                            FieldSpec("adjust", 8L, 4L),
                            FieldSpec("timerRate", 4L, 4L),
                            FieldSpec("timerScale", 4L, 4L),
                            FieldSpec("timerLoad", 4L, 4L),
                            FieldSpec("intr", 4L, 4L),
                            FieldSpec("epoch", 4L, 4L),
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("rrIntervalMul", 4L, 4L),
                            FieldSpec("timerLoadHi", 4L, 4L),
                            FieldSpec("nsecStable", 8L, 8L),
                            FieldSpec("timerLoadMax", 8L, 8L),
                            FieldSpec("timerProgTime", 4L, 4L),
                            FieldSpec("spare", 28L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    QtimeEntry(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (Clockadjust.typeLayout()).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.I32).readNative(addr + 44L),
                        (PrimitiveLayouts.U32).readNative(addr + 48L),
                        (PrimitiveLayouts.I32).readNative(addr + 52L),
                        (PrimitiveLayouts.U32).readNative(addr + 56L),
                        (PrimitiveLayouts.U32).readNative(addr + 60L),
                        (PrimitiveLayouts.U32).readNative(addr + 64L),
                        (PrimitiveLayouts.U32).readNative(addr + 68L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveLayouts.U32).readNative(addr + 88L),
                        (PrimitiveArrayLayouts.uIntArray(7)).readNative(addr + 92L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.cyclesPerSec)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.nsecTodAdjust)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.nsec)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.nsecInc)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.bootTime)
                    (Clockadjust.typeLayout()).writeNative(addr + 32L, value.adjust)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.timerRate)
                    (PrimitiveLayouts.I32).writeNative(addr + 44L, value.timerScale)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.timerLoad)
                    (PrimitiveLayouts.I32).writeNative(addr + 52L, value.intr)
                    (PrimitiveLayouts.U32).writeNative(addr + 56L, value.epoch)
                    (PrimitiveLayouts.U32).writeNative(addr + 60L, value.flags)
                    (PrimitiveLayouts.U32).writeNative(addr + 64L, value.rrIntervalMul)
                    (PrimitiveLayouts.U32).writeNative(addr + 68L, value.timerLoadHi)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.nsecStable)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.timerLoadMax)
                    (PrimitiveLayouts.U32).writeNative(addr + 88L, value.timerProgTime)
                    (PrimitiveArrayLayouts.uIntArray(7)).writeNative(addr + 92L, value.spare)
                },
            )

        public fun typeLayout(): StructTypeLayout<QtimeEntry> = TYPE_LAYOUT
    }
}

public open class SchedInfo(
    public var priorityMin: CInt,
    public var priorityMax: CInt,
    public var interval: ULong,
    public var priorityPriv: CInt,
    public var reserved: MutableList<CInt>,
) {
    public open fun clone(): SchedInfo = SchedInfo(priorityMin, priorityMax, interval, priorityPriv, reserved.toMutableList())

    override fun toString(): String = "_sched_info { priority_min: $priorityMin, priority_max: $priorityMax, interval: $interval, priority_priv: $priorityPriv, reserved: $reserved }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SchedInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SchedInfo",
                    fields =
                        listOf(
                            FieldSpec("priorityMin", 4L, 4L),
                            FieldSpec("priorityMax", 4L, 4L),
                            FieldSpec("interval", 8L, 8L),
                            FieldSpec("priorityPriv", 4L, 4L),
                            FieldSpec("reserved", 44L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SchedInfo(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 11)).readNative(addr + 20L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.priorityMin)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.priorityMax)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.interval)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.priorityPriv)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 11)).writeNative(addr + 20L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<SchedInfo> = TYPE_LAYOUT
    }
}

public open class TimerInfo(
    public var itime: Itimer,
    public var otime: Itimer,
    public var flags: UInt,
    public var tid: Int,
    public var notify: Int,
    public var clockid: ClockidT,
    public var overruns: UInt,
    public var event: Sigevent,
) {
    public open fun clone(): TimerInfo = TimerInfo(itime, otime, flags, tid, notify, clockid, overruns, event)

    override fun toString(): String = "_timer_info { itime: $itime, otime: $otime, flags: $flags, tid: $tid, notify: $notify, clockid: $clockid, overruns: $overruns, event: $event }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TimerInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TimerInfo",
                    fields =
                        listOf(
                            FieldSpec("itime", 16L, 8L),
                            FieldSpec("otime", 16L, 8L),
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("tid", 4L, 4L),
                            FieldSpec("notify", 4L, 4L),
                            FieldSpec("clockid", 4L, 4L),
                            FieldSpec("overruns", 4L, 4L),
                            FieldSpec("event", Sigevent.typeLayout().sizeBytes, Sigevent.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    TimerInfo(
                        (Itimer.typeLayout()).readNative(addr),
                        (Itimer.typeLayout()).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.I32).readNative(addr + 36L),
                        (PrimitiveLayouts.I32).readNative(addr + 40L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 44L),
                        (PrimitiveLayouts.U32).readNative(addr + 48L),
                        (Sigevent.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("event")),
                    )
                },
                { addr, value ->
                    (Itimer.typeLayout()).writeNative(addr, value.itime)
                    (Itimer.typeLayout()).writeNative(addr + 16L, value.otime)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.flags)
                    (PrimitiveLayouts.I32).writeNative(addr + 36L, value.tid)
                    (PrimitiveLayouts.I32).writeNative(addr + 40L, value.notify)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 44L, value.clockid)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.overruns)
                    (Sigevent.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("event"), value.event)
                },
            )

        public fun typeLayout(): StructTypeLayout<TimerInfo> = TYPE_LAYOUT
    }
}

public open class Clockperiod(
    public var nsec: UInt,
    public var fract: Int,
) {
    public open fun clone(): Clockperiod = Clockperiod(nsec, fract)

    override fun toString(): String = "_clockperiod { nsec: $nsec, fract: $fract }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Clockperiod> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Clockperiod",
                    fields =
                        listOf(
                            FieldSpec("nsec", 4L, 4L),
                            FieldSpec("fract", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Clockperiod(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.nsec)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.fract)
                },
            )

        public fun typeLayout(): StructTypeLayout<Clockperiod> = TYPE_LAYOUT
    }
}

public open class SyspageEntry(
    public var size: UShort,
    public var totalSize: UShort,
    public var type: UShort,
    public var numCpu: UShort,
    public var systemPrivate: SyspageEntryInfo,
    public var oldAsinfo: SyspageEntryInfo,
    public var mangleNameToCauseCompilationErrsMeminfo: SyspageEntryInfo,
    public var hwinfo: SyspageEntryInfo,
    public var oldCpuinfo: SyspageEntryInfo,
    public var oldCacheattr: SyspageEntryInfo,
    public var qtime: SyspageEntryInfo,
    public var callout: SyspageEntryInfo,
    public var callin: SyspageEntryInfo,
    public var typedStrings: SyspageEntryInfo,
    public var strings: SyspageEntryInfo,
    public var oldIntrinfo: SyspageEntryInfo,
    public var smp: SyspageEntryInfo,
    public var pminfo: SyspageEntryInfo,
    public var oldMdriver: SyspageEntryInfo,
    public var spare0: UIntArray,
    public var reserved: UByteArray,
    // anonymous union with architecture dependent structs
    public var newAsinfo: SyspageArrayInfo,
    public var newCpuinfo: SyspageArrayInfo,
    public var newCacheattr: SyspageArrayInfo,
    public var newIntrinfo: SyspageArrayInfo,
    public var newMdriver: SyspageArrayInfo,
) {
    public open fun clone(): SyspageEntry = SyspageEntry(size, totalSize, type, numCpu, systemPrivate, oldAsinfo, mangleNameToCauseCompilationErrsMeminfo, hwinfo, oldCpuinfo, oldCacheattr, qtime, callout, callin, typedStrings, strings, oldIntrinfo, smp, pminfo, oldMdriver, spare0.copyOf(), reserved.copyOf(), newAsinfo, newCpuinfo, newCacheattr, newIntrinfo, newMdriver)

    override fun toString(): String = "syspage_entry { size: $size, total_size: $totalSize, type_: $type, num_cpu: $numCpu, system_private: $systemPrivate, old_asinfo: $oldAsinfo, __mangle_name_to_cause_compilation_errs_meminfo: $mangleNameToCauseCompilationErrsMeminfo, hwinfo: $hwinfo, old_cpuinfo: $oldCpuinfo, old_cacheattr: $oldCacheattr, qtime: $qtime, callout: $callout, callin: $callin, typed_strings: $typedStrings, strings: $strings, old_intrinfo: $oldIntrinfo, smp: $smp, pminfo: $pminfo, old_mdriver: $oldMdriver, spare0: ${spare0.asList()}, __reserved: ${reserved.asList()}, new_asinfo: $newAsinfo, new_cpuinfo: $newCpuinfo, new_cacheattr: $newCacheattr, new_intrinfo: $newIntrinfo, new_mdriver: $newMdriver }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SyspageEntry> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SyspageEntry",
                    fields =
                        listOf(
                            FieldSpec("size", 2L, 2L),
                            FieldSpec("totalSize", 2L, 2L),
                            FieldSpec("type", 2L, 2L),
                            FieldSpec("numCpu", 2L, 2L),
                            FieldSpec("systemPrivate", 4L, 2L),
                            FieldSpec("oldAsinfo", 4L, 2L),
                            FieldSpec("mangleNameToCauseCompilationErrsMeminfo", 4L, 2L),
                            FieldSpec("hwinfo", 4L, 2L),
                            FieldSpec("oldCpuinfo", 4L, 2L),
                            FieldSpec("oldCacheattr", 4L, 2L),
                            FieldSpec("qtime", 4L, 2L),
                            FieldSpec("callout", 4L, 2L),
                            FieldSpec("callin", 4L, 2L),
                            FieldSpec("typedStrings", 4L, 2L),
                            FieldSpec("strings", 4L, 2L),
                            FieldSpec("oldIntrinfo", 4L, 2L),
                            FieldSpec("smp", 4L, 2L),
                            FieldSpec("pminfo", 4L, 2L),
                            FieldSpec("oldMdriver", 4L, 2L),
                            FieldSpec("spare0", 4L, 4L),
                            FieldSpec("reserved", 160L, 1L),
                            FieldSpec("newAsinfo", 6L, 2L),
                            FieldSpec("newCpuinfo", 6L, 2L),
                            FieldSpec("newCacheattr", 6L, 2L),
                            FieldSpec("newIntrinfo", 6L, 2L),
                            FieldSpec("newMdriver", 6L, 2L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 8L,
                ),
                { addr ->
                    SyspageEntry(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (SyspageEntryInfo.typeLayout()).readNative(addr + 8L),
                        (SyspageEntryInfo.typeLayout()).readNative(addr + 12L),
                        (SyspageEntryInfo.typeLayout()).readNative(addr + 16L),
                        (SyspageEntryInfo.typeLayout()).readNative(addr + 20L),
                        (SyspageEntryInfo.typeLayout()).readNative(addr + 24L),
                        (SyspageEntryInfo.typeLayout()).readNative(addr + 28L),
                        (SyspageEntryInfo.typeLayout()).readNative(addr + 32L),
                        (SyspageEntryInfo.typeLayout()).readNative(addr + 36L),
                        (SyspageEntryInfo.typeLayout()).readNative(addr + 40L),
                        (SyspageEntryInfo.typeLayout()).readNative(addr + 44L),
                        (SyspageEntryInfo.typeLayout()).readNative(addr + 48L),
                        (SyspageEntryInfo.typeLayout()).readNative(addr + 52L),
                        (SyspageEntryInfo.typeLayout()).readNative(addr + 56L),
                        (SyspageEntryInfo.typeLayout()).readNative(addr + 60L),
                        (SyspageEntryInfo.typeLayout()).readNative(addr + 64L),
                        (PrimitiveArrayLayouts.uIntArray(1)).readNative(addr + 68L),
                        (PrimitiveArrayLayouts.uByteArray(160)).readNative(addr + 72L),
                        (SyspageArrayInfo.typeLayout()).readNative(addr + 232L),
                        (SyspageArrayInfo.typeLayout()).readNative(addr + 238L),
                        (SyspageArrayInfo.typeLayout()).readNative(addr + 244L),
                        (SyspageArrayInfo.typeLayout()).readNative(addr + 250L),
                        (SyspageArrayInfo.typeLayout()).readNative(addr + 256L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.size)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.totalSize)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.type)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.numCpu)
                    (SyspageEntryInfo.typeLayout()).writeNative(addr + 8L, value.systemPrivate)
                    (SyspageEntryInfo.typeLayout()).writeNative(addr + 12L, value.oldAsinfo)
                    (SyspageEntryInfo.typeLayout()).writeNative(addr + 16L, value.mangleNameToCauseCompilationErrsMeminfo)
                    (SyspageEntryInfo.typeLayout()).writeNative(addr + 20L, value.hwinfo)
                    (SyspageEntryInfo.typeLayout()).writeNative(addr + 24L, value.oldCpuinfo)
                    (SyspageEntryInfo.typeLayout()).writeNative(addr + 28L, value.oldCacheattr)
                    (SyspageEntryInfo.typeLayout()).writeNative(addr + 32L, value.qtime)
                    (SyspageEntryInfo.typeLayout()).writeNative(addr + 36L, value.callout)
                    (SyspageEntryInfo.typeLayout()).writeNative(addr + 40L, value.callin)
                    (SyspageEntryInfo.typeLayout()).writeNative(addr + 44L, value.typedStrings)
                    (SyspageEntryInfo.typeLayout()).writeNative(addr + 48L, value.strings)
                    (SyspageEntryInfo.typeLayout()).writeNative(addr + 52L, value.oldIntrinfo)
                    (SyspageEntryInfo.typeLayout()).writeNative(addr + 56L, value.smp)
                    (SyspageEntryInfo.typeLayout()).writeNative(addr + 60L, value.pminfo)
                    (SyspageEntryInfo.typeLayout()).writeNative(addr + 64L, value.oldMdriver)
                    (PrimitiveArrayLayouts.uIntArray(1)).writeNative(addr + 68L, value.spare0)
                    (PrimitiveArrayLayouts.uByteArray(160)).writeNative(addr + 72L, value.reserved)
                    (SyspageArrayInfo.typeLayout()).writeNative(addr + 232L, value.newAsinfo)
                    (SyspageArrayInfo.typeLayout()).writeNative(addr + 238L, value.newCpuinfo)
                    (SyspageArrayInfo.typeLayout()).writeNative(addr + 244L, value.newCacheattr)
                    (SyspageArrayInfo.typeLayout()).writeNative(addr + 250L, value.newIntrinfo)
                    (SyspageArrayInfo.typeLayout()).writeNative(addr + 256L, value.newMdriver)
                },
            )

        public fun typeLayout(): StructTypeLayout<SyspageEntry> = TYPE_LAYOUT
    }
}

public val SYSMGR_PID: UInt = 1u

public val SYSMGR_CHID: UInt = 1u

public val NTO_SIDE_CHANNEL: UInt = 1073741824u

public val SYSMGR_COID: UInt = NTO_SIDE_CHANNEL

public val SYSMGR_HANDLE: UInt = 0u

public val STATE_DEAD: CInt = 0x00.toCInt()

public val STATE_RUNNING: CInt = 0x01.toCInt()

public val STATE_READY: CInt = 0x02.toCInt()

public val STATE_STOPPED: CInt = 0x03.toCInt()

public val STATE_SEND: CInt = 0x04.toCInt()

public val STATE_RECEIVE: CInt = 0x05.toCInt()

public val STATE_REPLY: CInt = 0x06.toCInt()

public val STATE_STACK: CInt = 0x07.toCInt()

public val STATE_WAITTHREAD: CInt = 0x08.toCInt()

public val STATE_WAITPAGE: CInt = 0x09.toCInt()

public val STATE_SIGSUSPEND: CInt = 0x0a.toCInt()

public val STATE_SIGWAITINFO: CInt = 0x0b.toCInt()

public val STATE_NANOSLEEP: CInt = 0x0c.toCInt()

public val STATE_MUTEX: CInt = 0x0d.toCInt()

public val STATE_CONDVAR: CInt = 0x0e.toCInt()

public val STATE_JOIN: CInt = 0x0f.toCInt()

public val STATE_INTR: CInt = 0x10.toCInt()

public val STATE_SEM: CInt = 0x11.toCInt()

public val STATE_WAITCTX: CInt = 0x12.toCInt()

public val STATE_NET_SEND: CInt = 0x13.toCInt()

public val STATE_NET_REPLY: CInt = 0x14.toCInt()

public val STATE_MAX: CInt = 0x18.toCInt()

public val NTO_TIMEOUT_RECEIVE: Int = 1 shl STATE_RECEIVE.toInt()

public val NTO_TIMEOUT_SEND: Int = 1 shl STATE_SEND.toInt()

public val NTO_TIMEOUT_REPLY: Int = 1 shl STATE_REPLY.toInt()

public val NTO_TIMEOUT_SIGSUSPEND: Int = 1 shl STATE_SIGSUSPEND.toInt()

public val NTO_TIMEOUT_SIGWAITINFO: Int = 1 shl STATE_SIGWAITINFO.toInt()

public val NTO_TIMEOUT_NANOSLEEP: Int = 1 shl STATE_NANOSLEEP.toInt()

public val NTO_TIMEOUT_MUTEX: Int = 1 shl STATE_MUTEX.toInt()

public val NTO_TIMEOUT_CONDVAR: Int = 1 shl STATE_CONDVAR.toInt()

public val NTO_TIMEOUT_JOIN: Int = 1 shl STATE_JOIN.toInt()

public val NTO_TIMEOUT_INTR: Int = 1 shl STATE_INTR.toInt()

public val NTO_TIMEOUT_SEM: Int = 1 shl STATE_SEM.toInt()

public val NTO_MI_ENDIAN_BIG: UInt = 1u

public val NTO_MI_ENDIAN_DIFF: UInt = 2u

public val NTO_MI_UNBLOCK_REQ: UInt = 256u

public val NTO_MI_NET_CRED_DIRTY: UInt = 512u

public val NTO_MI_CONSTRAINED: UInt = 1024u

public val NTO_MI_CHROOT: UInt = 2048u

public val NTO_MI_BITS_64: UInt = 4096u

public val NTO_MI_BITS_DIFF: UInt = 8192u

public val NTO_MI_SANDBOX: UInt = 16384u

public val NTO_CI_ENDIAN_BIG: UInt = 1u

public val NTO_CI_BKGND_PGRP: UInt = 4u

public val NTO_CI_ORPHAN_PGRP: UInt = 8u

public val NTO_CI_STOPPED: UInt = 128u

public val NTO_CI_UNABLE: UInt = 256u

public val NTO_CI_TYPE_ID: UInt = 512u

public val NTO_CI_CHROOT: UInt = 2048u

public val NTO_CI_BITS_64: UInt = 4096u

public val NTO_CI_SANDBOX: UInt = 16384u

public val NTO_CI_LOADER: UInt = 32768u

public val NTO_CI_FULL_GROUPS: UInt = 2147483648u

public val NTO_TI_ACTIVE: UInt = 1u

public val NTO_TI_ABSOLUTE: UInt = 2u

public val NTO_TI_EXPIRED: UInt = 4u

public val NTO_TI_TOD_BASED: UInt = 8u

public val NTO_TI_TARGET_PROCESS: UInt = 16u

public val NTO_TI_REPORT_TOLERANCE: UInt = 32u

public val NTO_TI_PRECISE: UInt = 64u

public val NTO_TI_TOLERANT: UInt = 128u

public val NTO_TI_WAKEUP: UInt = 256u

public val NTO_TI_PROCESS_TOLERANT: UInt = 512u

public val NTO_TI_HIGH_RESOLUTION: UInt = 1024u

public val PULSE_TYPE: UInt = 0u

public val PULSE_SUBTYPE: UInt = 0u

public val PULSE_CODE_UNBLOCK: Int = -32

public val PULSE_CODE_DISCONNECT: Int = -33

public val PULSE_CODE_THREADDEATH: Int = -34

public val PULSE_CODE_COIDDEATH: Int = -35

public val PULSE_CODE_NET_ACK: Int = -36

public val PULSE_CODE_NET_UNBLOCK: Int = -37

public val PULSE_CODE_NET_DETACH: Int = -38

public val PULSE_CODE_RESTART: Int = -39

public val PULSE_CODE_NORESTART: Int = -40

public val PULSE_CODE_UNBLOCK_RESTART: Int = -41

public val PULSE_CODE_UNBLOCK_TIMER: Int = -42

public val PULSE_CODE_MINAVAIL: UInt = 0u

public val PULSE_CODE_MAXAVAIL: UInt = 127u

public val NTO_HARD_FLAGS_END: UInt = 1u

public val NTO_PULSE_IF_UNIQUE: UInt = 4096u

public val NTO_PULSE_REPLACE: UInt = 8192u

public val NTO_PF_NOCLDSTOP: UInt = 1u

public val NTO_PF_LOADING: UInt = 2u

public val NTO_PF_TERMING: UInt = 4u

public val NTO_PF_ZOMBIE: UInt = 8u

public val NTO_PF_NOZOMBIE: UInt = 16u

public val NTO_PF_FORKED: UInt = 32u

public val NTO_PF_ORPHAN_PGRP: UInt = 64u

public val NTO_PF_STOPPED: UInt = 128u

public val NTO_PF_DEBUG_STOPPED: UInt = 256u

public val NTO_PF_BKGND_PGRP: UInt = 512u

public val NTO_PF_NOISYNC: UInt = 1024u

public val NTO_PF_CONTINUED: UInt = 2048u

public val NTO_PF_CHECK_INTR: UInt = 4096u

public val NTO_PF_COREDUMP: UInt = 8192u

public val NTO_PF_RING0: UInt = 32768u

public val NTO_PF_SLEADER: UInt = 65536u

public val NTO_PF_WAITINFO: UInt = 131072u

public val NTO_PF_DESTROYALL: UInt = 524288u

public val NTO_PF_NOCOREDUMP: UInt = 1048576u

public val NTO_PF_WAITDONE: UInt = 4194304u

public val NTO_PF_TERM_WAITING: UInt = 8388608u

public val NTO_PF_ASLR: UInt = 16777216u

public val NTO_PF_EXECED: UInt = 33554432u

public val NTO_PF_APP_STOPPED: UInt = 67108864u

public val NTO_PF_64BIT: UInt = 134217728u

public val NTO_PF_NET: UInt = 268435456u

public val NTO_PF_NOLAZYSTACK: UInt = 536870912u

public val NTO_PF_NOEXEC_STACK: UInt = 1073741824u

public val NTO_PF_LOADER_PERMS: UInt = 2147483648u

public val NTO_TF_INTR_PENDING: UInt = 65536u

public val NTO_TF_DETACHED: UInt = 131072u

public val NTO_TF_SHR_MUTEX: UInt = 262144u

public val NTO_TF_SHR_MUTEX_EUID: UInt = 524288u

public val NTO_TF_THREADS_HOLD: UInt = 1048576u

public val NTO_TF_UNBLOCK_REQ: UInt = 4194304u

public val NTO_TF_ALIGN_FAULT: UInt = 16777216u

public val NTO_TF_SSTEP: UInt = 33554432u

public val NTO_TF_ALLOCED_STACK: UInt = 67108864u

public val NTO_TF_NOMULTISIG: UInt = 134217728u

public val NTO_TF_LOW_LATENCY: UInt = 268435456u

public val NTO_TF_IOPRIV: UInt = 2147483648u

public val NTO_TCTL_IO_PRIV: UInt = 1u

public val NTO_TCTL_THREADS_HOLD: UInt = 2u

public val NTO_TCTL_THREADS_CONT: UInt = 3u

public val NTO_TCTL_RUNMASK: UInt = 4u

public val NTO_TCTL_ALIGN_FAULT: UInt = 5u

public val NTO_TCTL_RUNMASK_GET_AND_SET: UInt = 6u

public val NTO_TCTL_PERFCOUNT: UInt = 7u

public val NTO_TCTL_ONE_THREAD_HOLD: UInt = 8u

public val NTO_TCTL_ONE_THREAD_CONT: UInt = 9u

public val NTO_TCTL_RUNMASK_GET_AND_SET_INHERIT: UInt = 10u

public val NTO_TCTL_NAME: UInt = 11u

public val NTO_TCTL_RCM_GET_AND_SET: UInt = 12u

public val NTO_TCTL_SHR_MUTEX: UInt = 13u

public val NTO_TCTL_IO: UInt = 14u

public val NTO_TCTL_NET_KIF_GET_AND_SET: UInt = 15u

public val NTO_TCTL_LOW_LATENCY: UInt = 16u

public val NTO_TCTL_ADD_EXIT_EVENT: UInt = 17u

public val NTO_TCTL_DEL_EXIT_EVENT: UInt = 18u

public val NTO_TCTL_IO_LEVEL: UInt = 19u

public val NTO_TCTL_RESERVED: UInt = 2147483648u

public val NTO_TCTL_IO_LEVEL_INHERIT: UInt = 1073741824u

public val NTO_IO_LEVEL_NONE: UInt = 1u

public val NTO_IO_LEVEL_1: UInt = 2u

public val NTO_IO_LEVEL_2: UInt = 3u

public val NTO_THREAD_NAME_MAX: UInt = 100u

public val NTO_CHF_FIXED_PRIORITY: UInt = 1u

public val NTO_CHF_UNBLOCK: UInt = 2u

public val NTO_CHF_THREAD_DEATH: UInt = 4u

public val NTO_CHF_DISCONNECT: UInt = 8u

public val NTO_CHF_NET_MSG: UInt = 16u

public val NTO_CHF_SENDER_LEN: UInt = 32u

public val NTO_CHF_COID_DISCONNECT: UInt = 64u

public val NTO_CHF_REPLY_LEN: UInt = 128u

public val NTO_CHF_PULSE_POOL: UInt = 256u

public val NTO_CHF_ASYNC_NONBLOCK: UInt = 512u

public val NTO_CHF_ASYNC: UInt = 1024u

public val NTO_CHF_GLOBAL: UInt = 2048u

public val NTO_CHF_PRIVATE: UInt = 4096u

public val NTO_CHF_MSG_PAUSING: UInt = 8192u

public val NTO_CHF_INHERIT_RUNMASK: UInt = 16384u

public val NTO_CHF_UNBLOCK_TIMER: UInt = 32768u

public val NTO_CHO_CUSTOM_EVENT: UInt = 1u

public val NTO_COF_CLOEXEC: UInt = 1u

public val NTO_COF_DEAD: UInt = 2u

public val NTO_COF_NOSHARE: UInt = 64u

public val NTO_COF_NETCON: UInt = 128u

public val NTO_COF_NONBLOCK: UInt = 256u

public val NTO_COF_ASYNC: UInt = 512u

public val NTO_COF_GLOBAL: UInt = 1024u

public val NTO_COF_NOEVENT: UInt = 2048u

public val NTO_COF_INSECURE: UInt = 4096u

public val NTO_COF_REG_EVENTS: UInt = 8192u

public val NTO_COF_UNREG_EVENTS: UInt = 16384u

public val NTO_COF_MASK: UInt = 65535u

public val NTO_CONNECTION_SCOID: UInt = 65536u

public val NTO_GLOBAL_CHANNEL: UInt = 1073741824u

public val NTO_TIMEOUT_MASK: UInt = (1u shl STATE_MAX.toInt()) - 1u

public val NTO_TIMEOUT_ACTIVE: UInt = 1u shl STATE_MAX.toInt()

public val NTO_TIMEOUT_IMMEDIATE: UInt = 1u shl (STATE_MAX + 1.toCInt()).toInt()

public val NTO_IC_LATENCY: UInt = 0u

public val NTO_INTR_FLAGS_END: UInt = 1u

public val NTO_INTR_FLAGS_NO_UNMASK: UInt = 2u

public val NTO_INTR_FLAGS_PROCESS: UInt = 4u

public val NTO_INTR_FLAGS_TRK_MSK: UInt = 8u

public val NTO_INTR_FLAGS_ARRAY: UInt = 16u

public val NTO_INTR_FLAGS_EXCLUSIVE: UInt = 32u

public val NTO_INTR_FLAGS_FPU: UInt = 64u

public val NTO_INTR_CLASS_EXTERNAL: UInt = 0u

public val NTO_INTR_CLASS_SYNTHETIC: UInt = 2147418112u

public val NTO_INTR_SPARE: UInt = 2147483647u

public val NTO_HOOK_IDLE: UInt = 2147418113u

public val NTO_HOOK_OVERDRIVE: UInt = 2147418114u

public val NTO_HOOK_LAST: UInt = 2147418114u

public val NTO_HOOK_IDLE2_FLAG: UInt = 32768u

public val NTO_IH_CMD_SLEEP_SETUP: UInt = 1u

public val NTO_IH_CMD_SLEEP_BLOCK: UInt = 2u

public val NTO_IH_CMD_SLEEP_WAKEUP: UInt = 4u

public val NTO_IH_CMD_SLEEP_ONLINE: UInt = 8u

public val NTO_IH_RESP_NEEDS_BLOCK: UInt = 1u

public val NTO_IH_RESP_NEEDS_WAKEUP: UInt = 2u

public val NTO_IH_RESP_NEEDS_ONLINE: UInt = 4u

public val NTO_IH_RESP_SYNC_TIME: UInt = 16u

public val NTO_IH_RESP_SYNC_TLB: UInt = 32u

public val NTO_IH_RESP_SUGGEST_OFFLINE: UInt = 256u

public val NTO_IH_RESP_SLEEP_MODE_REACHED: UInt = 512u

public val NTO_IH_RESP_DELIVER_INTRS: UInt = 1024u

public val NTO_READIOV_SEND: UInt = 0u

public val NTO_READIOV_REPLY: UInt = 1u

public val NTO_KEYDATA_VTID: UInt = 2147483648u

public val NTO_KEYDATA_PATHSIGN: UInt = 32768u

public val NTO_KEYDATA_OP_MASK: UInt = 255u

public val NTO_KEYDATA_VERIFY: UInt = 0u

public val NTO_KEYDATA_CALCULATE: UInt = 1u

public val NTO_KEYDATA_CALCULATE_REUSE: UInt = 2u

public val NTO_KEYDATA_PATHSIGN_VERIFY: UInt = 32768u

public val NTO_KEYDATA_PATHSIGN_CALCULATE: UInt = 32769u

public val NTO_KEYDATA_PATHSIGN_CALCULATE_REUSE: UInt = 32770u

public val NTO_SCTL_SETPRIOCEILING: UInt = 1u

public val NTO_SCTL_GETPRIOCEILING: UInt = 2u

public val NTO_SCTL_SETEVENT: UInt = 3u

public val NTO_SCTL_MUTEX_WAKEUP: UInt = 4u

public val NTO_SCTL_MUTEX_CONSISTENT: UInt = 5u

public val NTO_SCTL_SEM_VALUE: UInt = 6u

public val NTO_CLIENTINFO_GETGROUPS: UInt = 1u

public val NTO_CLIENTINFO_GETTYPEID: UInt = 2u

public expect fun channelCreate(flags: CUint): CInt

public expect fun channelCreateR(flags: CUint): CInt

public expect fun channelCreatePulsePool(flags: CUint, config: ConstPtr): CInt

public expect fun channelCreateExt(flags: CUint, mode: ModeT, bufsize: Usize, maxnumbuf: CUint, ev: ConstPtr, cred: MutPtr): CInt

public expect fun channelDestroy(chid: CInt): CInt

public expect fun channelDestroyR(chid: CInt): CInt

public expect fun connectAttach(nd: UInt, pid: PidT, chid: CInt, index: CUint, flags: CInt): CInt

public expect fun connectAttachR(nd: UInt, pid: PidT, chid: CInt, index: CUint, flags: CInt): CInt

// Note: The following function uses a structure defined in a header file
// which doesn't appear as part of the default headers found in a
// standard installation of Neutrino 7.1 SDP.  Commented out for now.
// pub fn ConnectAttachExt(
// __nd: u32,
// __pid: pidT,
// __chid: cInt,
// __index: cUint,
// __flags: cInt,
// __cd: *mut _asyncmsg_connection_descriptor,
// ) -> cInt;
public expect fun connectDetach(coid: CInt): CInt

public expect fun connectDetachR(coid: CInt): CInt

public expect fun connectServerInfo(pid: PidT, coid: CInt, info: MutPtr): CInt

public expect fun connectServerInfoR(pid: PidT, coid: CInt, info: MutPtr): CInt

public expect fun connectClientInfoExtraArgs(scoid: CInt, infoPp: MutPtr, ngroups: CInt, abilities: MutPtr, nable: CInt, typeId: MutPtr): CInt

public expect fun connectClientInfoExtraArgsR(scoid: CInt, infoPp: MutPtr, ngroups: CInt, abilities: MutPtr, nable: CInt, typeId: MutPtr): CInt

public expect fun connectClientInfo(scoid: CInt, info: MutPtr, ngroups: CInt): CInt

public expect fun connectClientInfoR(scoid: CInt, info: MutPtr, ngroups: CInt): CInt

public expect fun connectClientInfoExt(scoid: CInt, infoPp: MutPtr, flags: CInt): CInt

public expect fun clientInfoExtFree(infoPp: MutPtr): CInt

public expect fun connectClientInfoAble(scoid: CInt, infoPp: MutPtr, flags: CInt, abilities: MutPtr, nable: CInt): CInt

public expect fun connectFlags(pid: PidT, coid: CInt, mask: CUint, bits: CUint): CInt

public expect fun connectFlagsR(pid: PidT, coid: CInt, mask: CUint, bits: CUint): CInt

public expect fun channelConnectAttr(id: CUint, oldAttr: MutPtr, newAttr: MutPtr, flags: CUint): CInt

public expect fun msgSend(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong

public expect fun msgSendR(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong

public expect fun msgSendnc(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong

public expect fun msgSendncR(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong

public expect fun msgSendsv(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong

public expect fun msgSendsvR(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong

public expect fun msgSendsvnc(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong

public expect fun msgSendsvncR(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong

public expect fun msgSendvs(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong

public expect fun msgSendvsR(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong

public expect fun msgSendvsnc(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong

public expect fun msgSendvsncR(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong

public expect fun msgSendv(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong

public expect fun msgSendvR(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong

public expect fun msgSendvnc(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong

public expect fun msgSendvncR(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong

public expect fun msgReceive(chid: CInt, msg: MutPtr, bytes: Usize, info: MutPtr): CInt

public expect fun msgReceiveR(chid: CInt, msg: MutPtr, bytes: Usize, info: MutPtr): CInt

public expect fun msgReceivev(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt

public expect fun msgReceivevR(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt

public expect fun msgReceivePulse(chid: CInt, pulse: MutPtr, bytes: Usize, info: MutPtr): CInt

public expect fun msgReceivePulseR(chid: CInt, pulse: MutPtr, bytes: Usize, info: MutPtr): CInt

public expect fun msgReceivePulsev(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt

public expect fun msgReceivePulsevR(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt

public expect fun msgReply(rcvid: CInt, status: CLong, msg: ConstPtr, bytes: Usize): CInt

public expect fun msgReplyR(rcvid: CInt, status: CLong, msg: ConstPtr, bytes: Usize): CInt

public expect fun msgReplyv(rcvid: CInt, status: CLong, iov: ConstPtr, parts: Usize): CInt

public expect fun msgReplyvR(rcvid: CInt, status: CLong, iov: ConstPtr, parts: Usize): CInt

public expect fun msgReadiov(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize, flags: CInt): Isize

public expect fun msgReadiovR(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize, flags: CInt): Isize

public expect fun msgRead(rcvid: CInt, msg: MutPtr, bytes: Usize, offset: Usize): Isize

public expect fun msgReadR(rcvid: CInt, msg: MutPtr, bytes: Usize, offset: Usize): Isize

public expect fun msgReadv(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize

public expect fun msgReadvR(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize

public expect fun msgWrite(rcvid: CInt, msg: ConstPtr, bytes: Usize, offset: Usize): Isize

public expect fun msgWriteR(rcvid: CInt, msg: ConstPtr, bytes: Usize, offset: Usize): Isize

public expect fun msgWritev(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize

public expect fun msgWritevR(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize

public expect fun msgSendPulse(coid: CInt, priority: CInt, code: CInt, value: CInt): CInt

public expect fun msgSendPulseR(coid: CInt, priority: CInt, code: CInt, value: CInt): CInt

public expect fun msgSendPulsePtr(coid: CInt, priority: CInt, code: CInt, value: MutPtr): CInt

public expect fun msgSendPulsePtrR(coid: CInt, priority: CInt, code: CInt, value: MutPtr): CInt

public expect fun msgDeliverEvent(rcvid: CInt, event: ConstPtr): CInt

public expect fun msgDeliverEventR(rcvid: CInt, event: ConstPtr): CInt

public expect fun msgVerifyEvent(rcvid: CInt, event: ConstPtr): CInt

public expect fun msgVerifyEventR(rcvid: CInt, event: ConstPtr): CInt

public expect fun msgRegisterEvent(event: MutPtr, coid: CInt): CInt

public expect fun msgRegisterEventR(event: MutPtr, coid: CInt): CInt

public expect fun msgUnregisterEvent(event: ConstPtr): CInt

public expect fun msgUnregisterEventR(event: ConstPtr): CInt

public expect fun msgInfo(rcvid: CInt, info: MutPtr): CInt

public expect fun msgInfoR(rcvid: CInt, info: MutPtr): CInt

public expect fun msgKeyData(rcvid: CInt, oper: CInt, key: UInt, newkey: MutPtr, iov: ConstPtr, parts: CInt): CInt

public expect fun msgKeyDataR(rcvid: CInt, oper: CInt, key: UInt, newkey: MutPtr, iov: ConstPtr, parts: CInt): CInt

public expect fun msgError(rcvid: CInt, err: CInt): CInt

public expect fun msgErrorR(rcvid: CInt, err: CInt): CInt

public expect fun msgCurrent(rcvid: CInt): CInt

public expect fun msgCurrentR(rcvid: CInt): CInt

public expect fun msgSendAsyncGbl(coid: CInt, smsg: ConstPtr, sbytes: Usize, msgPrio: CUint): CInt

public expect fun msgSendAsync(coid: CInt): CInt

public expect fun msgReceiveAsyncGbl(chid: CInt, rmsg: MutPtr, rbytes: Usize, info: MutPtr, coid: CInt): CInt

public expect fun msgReceiveAsync(chid: CInt, iov: ConstPtr, parts: CUint): CInt

public expect fun msgPause(rcvid: CInt, cookie: CUint): CInt

public expect fun msgPauseR(rcvid: CInt, cookie: CUint): CInt

public expect fun signalKill(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: CInt): CInt

public expect fun signalKillR(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: CInt): CInt

public expect fun signalKillSigval(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: ConstPtr): CInt

public expect fun signalKillSigvalR(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: ConstPtr): CInt

public expect fun signalReturn(info: MutPtr): CInt

public expect fun signalFault(sigcode: CUint, regs: MutPtr, refaddr: Usize): CInt

public expect fun signalAction(pid: PidT, sigstub: CFnPtr, signo: CInt, act: ConstPtr, oact: MutPtr): CInt

public expect fun signalActionR(pid: PidT, sigstub: CFnPtr, signo: CInt, act: ConstPtr, oact: MutPtr): CInt

public expect fun signalProcmask(pid: PidT, tid: CInt, how: CInt, set: ConstPtr, oldset: MutPtr): CInt

public expect fun signalProcmaskR(pid: PidT, tid: CInt, how: CInt, set: ConstPtr, oldset: MutPtr): CInt

public expect fun signalSuspend(set: ConstPtr): CInt

public expect fun signalSuspendR(set: ConstPtr): CInt

public expect fun signalWaitinfo(set: ConstPtr, info: MutPtr): CInt

public expect fun signalWaitinfoR(set: ConstPtr, info: MutPtr): CInt

public expect fun signalWaitinfoMask(set: ConstPtr, info: MutPtr, mask: ConstPtr): CInt

public expect fun signalWaitinfoMaskR(set: ConstPtr, info: MutPtr, mask: ConstPtr): CInt

public expect fun threadCreate(pid: PidT, func: CFnPtr, arg: MutPtr, attr: ConstPtr): CInt

public expect fun threadCreateR(pid: PidT, func: CFnPtr, arg: MutPtr, attr: ConstPtr): CInt

public expect fun threadDestroy(tid: CInt, priority: CInt, status: MutPtr): CInt

public expect fun threadDestroyR(tid: CInt, priority: CInt, status: MutPtr): CInt

public expect fun threadDetach(tid: CInt): CInt

public expect fun threadDetachR(tid: CInt): CInt

public expect fun threadJoin(tid: CInt, status: MutPtr): CInt

public expect fun threadJoinR(tid: CInt, status: MutPtr): CInt

public expect fun threadCancel(tid: CInt, canstub: CFnPtr): CInt

public expect fun threadCancelR(tid: CInt, canstub: CFnPtr): CInt

public expect fun threadCtl(cmd: CInt, data: MutPtr): CInt

public expect fun threadCtlR(cmd: CInt, data: MutPtr): CInt

public expect fun threadCtlExt(pid: PidT, tid: CInt, cmd: CInt, data: MutPtr): CInt

public expect fun threadCtlExtR(pid: PidT, tid: CInt, cmd: CInt, data: MutPtr): CInt

public expect fun interruptHookTrace(handler: CFnPtr?, flags: CUint): CInt

public expect fun interruptHookIdle(handler: CFnPtr?, flags: CUint): CInt

public expect fun interruptHookIdle2(handler: CFnPtr?, flags: CUint): CInt

public expect fun interruptHookOverdriveEvent(event: ConstPtr, flags: CUint): CInt

public expect fun interruptAttachEvent(intr: CInt, event: ConstPtr, flags: CUint): CInt

public expect fun interruptAttachEventR(intr: CInt, event: ConstPtr, flags: CUint): CInt

public expect fun interruptAttach(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt

public expect fun interruptAttachR(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt

public expect fun interruptAttachArray(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt

public expect fun interruptAttachArrayR(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt

public expect fun interruptDetach(id: CInt): CInt

public expect fun interruptDetachR(id: CInt): CInt

public expect fun interruptWait(flags: CInt, timeout: ConstPtr): CInt

public expect fun interruptWaitR(flags: CInt, timeout: ConstPtr): CInt

public expect fun interruptCharacteristic(type: CInt, id: CInt, new: MutPtr, old: MutPtr): CInt

public expect fun interruptCharacteristicR(type: CInt, id: CInt, new: MutPtr, old: MutPtr): CInt

public expect fun schedGet(pid: PidT, tid: CInt, param: MutPtr): CInt

public expect fun schedGetR(pid: PidT, tid: CInt, param: MutPtr): CInt

public expect fun schedGetCpuNum(): CUint

public expect fun schedSet(pid: PidT, tid: CInt, algorithm: CInt, param: ConstPtr): CInt

public expect fun schedSetR(pid: PidT, tid: CInt, algorithm: CInt, param: ConstPtr): CInt

public expect fun schedInfo(pid: PidT, algorithm: CInt, info: MutPtr): CInt

public expect fun schedInfoR(pid: PidT, algorithm: CInt, info: MutPtr): CInt

public expect fun schedYield(): CInt

public expect fun schedYieldR(): CInt

public expect fun schedCtl(cmd: CInt, data: MutPtr, length: Usize): CInt

public expect fun schedCtlR(cmd: CInt, data: MutPtr, length: Usize): CInt

public expect fun schedJobCreate(job: MutPtr): CInt

public expect fun schedJobCreateR(job: MutPtr): CInt

public expect fun schedJobDestroy(job: MutPtr): CInt

public expect fun schedJobDestroyR(job: MutPtr): CInt

public expect fun schedWaypoint(job: MutPtr, new: ConstPtr, max: ConstPtr, old: MutPtr): CInt

public expect fun schedWaypointR(job: MutPtr, new: ConstPtr, max: ConstPtr, old: MutPtr): CInt

public expect fun timerCreate(id: ClockidT, notify: ConstPtr): CInt

public expect fun timerCreateR(id: ClockidT, notify: ConstPtr): CInt

public expect fun timerDestroy(id: TimerT): CInt

public expect fun timerDestroyR(id: TimerT): CInt

public expect fun timerSettime(id: TimerT, flags: CInt, itime: ConstPtr, oitime: MutPtr): CInt

public expect fun timerSettimeR(id: TimerT, flags: CInt, itime: ConstPtr, oitime: MutPtr): CInt

public expect fun timerInfo(pid: PidT, id: TimerT, flags: CInt, info: MutPtr): CInt

public expect fun timerInfoR(pid: PidT, id: TimerT, flags: CInt, info: MutPtr): CInt

public expect fun timerAlarm(id: ClockidT, itime: ConstPtr, otime: MutPtr): CInt

public expect fun timerAlarmR(id: ClockidT, itime: ConstPtr, otime: MutPtr): CInt

public expect fun timerTimeout(id: ClockidT, flags: CInt, notify: ConstPtr, ntime: ConstPtr, otime: MutPtr): CInt

public expect fun timerTimeoutR(id: ClockidT, flags: CInt, notify: ConstPtr, ntime: ConstPtr, otime: MutPtr): CInt

public expect fun syncTypeCreate(type: CUint, sync: MutPtr, attr: ConstPtr): CInt

public expect fun syncTypeCreateR(type: CUint, sync: MutPtr, attr: ConstPtr): CInt

public expect fun syncDestroy(sync: MutPtr): CInt

public expect fun syncDestroyR(sync: MutPtr): CInt

public expect fun syncCtl(cmd: CInt, sync: MutPtr, data: MutPtr): CInt

public expect fun syncCtlR(cmd: CInt, sync: MutPtr, data: MutPtr): CInt

public expect fun syncMutexEvent(sync: MutPtr, event: ConstPtr): CInt

public expect fun syncMutexEventR(sync: MutPtr, event: ConstPtr): CInt

public expect fun syncMutexLock(sync: MutPtr): CInt

public expect fun syncMutexLockR(sync: MutPtr): CInt

public expect fun syncMutexUnlock(sync: MutPtr): CInt

public expect fun syncMutexUnlockR(sync: MutPtr): CInt

public expect fun syncMutexRevive(sync: MutPtr): CInt

public expect fun syncMutexReviveR(sync: MutPtr): CInt

public expect fun syncCondvarWait(sync: MutPtr, mutex: MutPtr): CInt

public expect fun syncCondvarWaitR(sync: MutPtr, mutex: MutPtr): CInt

public expect fun syncCondvarSignal(sync: MutPtr, all: CInt): CInt

public expect fun syncCondvarSignalR(sync: MutPtr, all: CInt): CInt

public expect fun syncSemPost(sync: MutPtr): CInt

public expect fun syncSemPostR(sync: MutPtr): CInt

public expect fun syncSemWait(sync: MutPtr, tryto: CInt): CInt

public expect fun syncSemWaitR(sync: MutPtr, tryto: CInt): CInt

public expect fun clockTime(id: ClockidT, new: ConstPtr, old: MutPtr): CInt

public expect fun clockTimeR(id: ClockidT, new: ConstPtr, old: MutPtr): CInt

public expect fun clockAdjust(id: ClockidT, new: ConstPtr, old: MutPtr): CInt

public expect fun clockAdjustR(id: ClockidT, new: ConstPtr, old: MutPtr): CInt

public expect fun clockPeriod(id: ClockidT, new: ConstPtr, old: MutPtr, reserved: CInt): CInt

public expect fun clockPeriodR(id: ClockidT, new: ConstPtr, old: MutPtr, reserved: CInt): CInt

public expect fun clockId(pid: PidT, tid: CInt): CInt

public expect fun clockIdR(pid: PidT, tid: CInt): CInt

//
// Note: The following commented out functions are implemented in assembly.
// We can implmement them either via a C Note or rust's inline assembly.
//
// pub fn InterruptEnable();
// pub fn InterruptDisable();
public expect fun interruptMask(intr: CInt, id: CInt): CInt

public expect fun interruptUnmask(intr: CInt, id: CInt): CInt
