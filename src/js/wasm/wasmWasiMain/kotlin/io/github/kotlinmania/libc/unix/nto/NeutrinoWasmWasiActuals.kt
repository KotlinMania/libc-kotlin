@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.nto

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoChannelCreate")
private external fun wasiLibcUnixNtoNeutrinoChannelCreate(p0: Int): Int

public actual fun channelCreate(flags: CUint): CInt =
    wasiLibcUnixNtoNeutrinoChannelCreate(flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoChannelCreateR")
private external fun wasiLibcUnixNtoNeutrinoChannelCreateR(p0: Int): Int

public actual fun channelCreateR(flags: CUint): CInt =
    wasiLibcUnixNtoNeutrinoChannelCreateR(flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoChannelCreatePulsePool")
private external fun wasiLibcUnixNtoNeutrinoChannelCreatePulsePool(p0: Int, p1: Int): Int

public actual fun channelCreatePulsePool(flags: CUint, config: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoChannelCreatePulsePool(flags.toInt(), config.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoChannelCreateExt")
private external fun wasiLibcUnixNtoNeutrinoChannelCreateExt(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Int

public actual fun channelCreateExt(flags: CUint, mode: ModeT, bufsize: Usize, maxnumbuf: CUint, ev: ConstPtr, cred: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoChannelCreateExt(flags.toInt(), mode.toInt(), bufsize.toLong(), maxnumbuf.toInt(), ev.rawAddress.toInt(), cred.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoChannelDestroy")
private external fun wasiLibcUnixNtoNeutrinoChannelDestroy(p0: Int): Int

public actual fun channelDestroy(chid: CInt): CInt =
    wasiLibcUnixNtoNeutrinoChannelDestroy(chid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoChannelDestroyR")
private external fun wasiLibcUnixNtoNeutrinoChannelDestroyR(p0: Int): Int

public actual fun channelDestroyR(chid: CInt): CInt =
    wasiLibcUnixNtoNeutrinoChannelDestroyR(chid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoConnectAttach")
private external fun wasiLibcUnixNtoNeutrinoConnectAttach(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun connectAttach(nd: UInt, pid: PidT, chid: CInt, index: CUint, flags: CInt): CInt =
    wasiLibcUnixNtoNeutrinoConnectAttach(nd.toInt(), pid, chid.toInt(), index.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoConnectAttachR")
private external fun wasiLibcUnixNtoNeutrinoConnectAttachR(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun connectAttachR(nd: UInt, pid: PidT, chid: CInt, index: CUint, flags: CInt): CInt =
    wasiLibcUnixNtoNeutrinoConnectAttachR(nd.toInt(), pid, chid.toInt(), index.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoConnectDetach")
private external fun wasiLibcUnixNtoNeutrinoConnectDetach(p0: Int): Int

public actual fun connectDetach(coid: CInt): CInt =
    wasiLibcUnixNtoNeutrinoConnectDetach(coid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoConnectDetachR")
private external fun wasiLibcUnixNtoNeutrinoConnectDetachR(p0: Int): Int

public actual fun connectDetachR(coid: CInt): CInt =
    wasiLibcUnixNtoNeutrinoConnectDetachR(coid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoConnectServerInfo")
private external fun wasiLibcUnixNtoNeutrinoConnectServerInfo(p0: Int, p1: Int, p2: Int): Int

public actual fun connectServerInfo(pid: PidT, coid: CInt, info: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoConnectServerInfo(pid, coid.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoConnectServerInfoR")
private external fun wasiLibcUnixNtoNeutrinoConnectServerInfoR(p0: Int, p1: Int, p2: Int): Int

public actual fun connectServerInfoR(pid: PidT, coid: CInt, info: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoConnectServerInfoR(pid, coid.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoConnectClientInfoExtraArgs")
private external fun wasiLibcUnixNtoNeutrinoConnectClientInfoExtraArgs(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun connectClientInfoExtraArgs(scoid: CInt, infoPp: MutPtr, ngroups: CInt, abilities: MutPtr, nable: CInt, typeId: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoConnectClientInfoExtraArgs(scoid.toInt(), infoPp.rawAddress.toInt(), ngroups.toInt(), abilities.rawAddress.toInt(), nable.toInt(), typeId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoConnectClientInfoExtraArgsR")
private external fun wasiLibcUnixNtoNeutrinoConnectClientInfoExtraArgsR(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun connectClientInfoExtraArgsR(scoid: CInt, infoPp: MutPtr, ngroups: CInt, abilities: MutPtr, nable: CInt, typeId: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoConnectClientInfoExtraArgsR(scoid.toInt(), infoPp.rawAddress.toInt(), ngroups.toInt(), abilities.rawAddress.toInt(), nable.toInt(), typeId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoConnectClientInfo")
private external fun wasiLibcUnixNtoNeutrinoConnectClientInfo(p0: Int, p1: Int, p2: Int): Int

public actual fun connectClientInfo(scoid: CInt, info: MutPtr, ngroups: CInt): CInt =
    wasiLibcUnixNtoNeutrinoConnectClientInfo(scoid.toInt(), info.rawAddress.toInt(), ngroups.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoConnectClientInfoR")
private external fun wasiLibcUnixNtoNeutrinoConnectClientInfoR(p0: Int, p1: Int, p2: Int): Int

public actual fun connectClientInfoR(scoid: CInt, info: MutPtr, ngroups: CInt): CInt =
    wasiLibcUnixNtoNeutrinoConnectClientInfoR(scoid.toInt(), info.rawAddress.toInt(), ngroups.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoConnectClientInfoExt")
private external fun wasiLibcUnixNtoNeutrinoConnectClientInfoExt(p0: Int, p1: Int, p2: Int): Int

public actual fun connectClientInfoExt(scoid: CInt, infoPp: MutPtr, flags: CInt): CInt =
    wasiLibcUnixNtoNeutrinoConnectClientInfoExt(scoid.toInt(), infoPp.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoClientInfoExtFree")
private external fun wasiLibcUnixNtoNeutrinoClientInfoExtFree(p0: Int): Int

public actual fun clientInfoExtFree(infoPp: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoClientInfoExtFree(infoPp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoConnectClientInfoAble")
private external fun wasiLibcUnixNtoNeutrinoConnectClientInfoAble(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun connectClientInfoAble(scoid: CInt, infoPp: MutPtr, flags: CInt, abilities: MutPtr, nable: CInt): CInt =
    wasiLibcUnixNtoNeutrinoConnectClientInfoAble(scoid.toInt(), infoPp.rawAddress.toInt(), flags.toInt(), abilities.rawAddress.toInt(), nable.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoConnectFlags")
private external fun wasiLibcUnixNtoNeutrinoConnectFlags(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun connectFlags(pid: PidT, coid: CInt, mask: CUint, bits: CUint): CInt =
    wasiLibcUnixNtoNeutrinoConnectFlags(pid, coid.toInt(), mask.toInt(), bits.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoConnectFlagsR")
private external fun wasiLibcUnixNtoNeutrinoConnectFlagsR(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun connectFlagsR(pid: PidT, coid: CInt, mask: CUint, bits: CUint): CInt =
    wasiLibcUnixNtoNeutrinoConnectFlagsR(pid, coid.toInt(), mask.toInt(), bits.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoChannelConnectAttr")
private external fun wasiLibcUnixNtoNeutrinoChannelConnectAttr(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun channelConnectAttr(id: CUint, oldAttr: MutPtr, newAttr: MutPtr, flags: CUint): CInt =
    wasiLibcUnixNtoNeutrinoChannelConnectAttr(id.toInt(), oldAttr.rawAddress.toInt(), newAttr.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgSend")
private external fun wasiLibcUnixNtoNeutrinoMsgSend(p0: Int, p1: Int, p2: Long, p3: Int, p4: Long): Long

public actual fun msgSend(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    wasiLibcUnixNtoNeutrinoMsgSend(coid.toInt(), smsg.rawAddress.toInt(), sbytes.toLong(), rmsg.rawAddress.toInt(), rbytes.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgSendR")
private external fun wasiLibcUnixNtoNeutrinoMsgSendR(p0: Int, p1: Int, p2: Long, p3: Int, p4: Long): Long

public actual fun msgSendR(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    wasiLibcUnixNtoNeutrinoMsgSendR(coid.toInt(), smsg.rawAddress.toInt(), sbytes.toLong(), rmsg.rawAddress.toInt(), rbytes.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgSendnc")
private external fun wasiLibcUnixNtoNeutrinoMsgSendnc(p0: Int, p1: Int, p2: Long, p3: Int, p4: Long): Long

public actual fun msgSendnc(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    wasiLibcUnixNtoNeutrinoMsgSendnc(coid.toInt(), smsg.rawAddress.toInt(), sbytes.toLong(), rmsg.rawAddress.toInt(), rbytes.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgSendncR")
private external fun wasiLibcUnixNtoNeutrinoMsgSendncR(p0: Int, p1: Int, p2: Long, p3: Int, p4: Long): Long

public actual fun msgSendncR(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    wasiLibcUnixNtoNeutrinoMsgSendncR(coid.toInt(), smsg.rawAddress.toInt(), sbytes.toLong(), rmsg.rawAddress.toInt(), rbytes.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgSendsv")
private external fun wasiLibcUnixNtoNeutrinoMsgSendsv(p0: Int, p1: Int, p2: Long, p3: Int, p4: Long): Long

public actual fun msgSendsv(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong =
    wasiLibcUnixNtoNeutrinoMsgSendsv(coid.toInt(), smsg.rawAddress.toInt(), sbytes.toLong(), riov.rawAddress.toInt(), rparts.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgSendsvR")
private external fun wasiLibcUnixNtoNeutrinoMsgSendsvR(p0: Int, p1: Int, p2: Long, p3: Int, p4: Long): Long

public actual fun msgSendsvR(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong =
    wasiLibcUnixNtoNeutrinoMsgSendsvR(coid.toInt(), smsg.rawAddress.toInt(), sbytes.toLong(), riov.rawAddress.toInt(), rparts.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgSendsvnc")
private external fun wasiLibcUnixNtoNeutrinoMsgSendsvnc(p0: Int, p1: Int, p2: Long, p3: Int, p4: Long): Long

public actual fun msgSendsvnc(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong =
    wasiLibcUnixNtoNeutrinoMsgSendsvnc(coid.toInt(), smsg.rawAddress.toInt(), sbytes.toLong(), riov.rawAddress.toInt(), rparts.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgSendsvncR")
private external fun wasiLibcUnixNtoNeutrinoMsgSendsvncR(p0: Int, p1: Int, p2: Long, p3: Int, p4: Long): Long

public actual fun msgSendsvncR(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong =
    wasiLibcUnixNtoNeutrinoMsgSendsvncR(coid.toInt(), smsg.rawAddress.toInt(), sbytes.toLong(), riov.rawAddress.toInt(), rparts.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgSendvs")
private external fun wasiLibcUnixNtoNeutrinoMsgSendvs(p0: Int, p1: Int, p2: Long, p3: Int, p4: Long): Long

public actual fun msgSendvs(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    wasiLibcUnixNtoNeutrinoMsgSendvs(coid.toInt(), siov.rawAddress.toInt(), sparts.toLong(), rmsg.rawAddress.toInt(), rbytes.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgSendvsR")
private external fun wasiLibcUnixNtoNeutrinoMsgSendvsR(p0: Int, p1: Int, p2: Long, p3: Int, p4: Long): Long

public actual fun msgSendvsR(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    wasiLibcUnixNtoNeutrinoMsgSendvsR(coid.toInt(), siov.rawAddress.toInt(), sparts.toLong(), rmsg.rawAddress.toInt(), rbytes.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgSendvsnc")
private external fun wasiLibcUnixNtoNeutrinoMsgSendvsnc(p0: Int, p1: Int, p2: Long, p3: Int, p4: Long): Long

public actual fun msgSendvsnc(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    wasiLibcUnixNtoNeutrinoMsgSendvsnc(coid.toInt(), siov.rawAddress.toInt(), sparts.toLong(), rmsg.rawAddress.toInt(), rbytes.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgSendvsncR")
private external fun wasiLibcUnixNtoNeutrinoMsgSendvsncR(p0: Int, p1: Int, p2: Long, p3: Int, p4: Long): Long

public actual fun msgSendvsncR(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    wasiLibcUnixNtoNeutrinoMsgSendvsncR(coid.toInt(), siov.rawAddress.toInt(), sparts.toLong(), rmsg.rawAddress.toInt(), rbytes.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgSendv")
private external fun wasiLibcUnixNtoNeutrinoMsgSendv(p0: Int, p1: Int, p2: Long, p3: Int, p4: Long): Long

public actual fun msgSendv(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong =
    wasiLibcUnixNtoNeutrinoMsgSendv(coid.toInt(), siov.rawAddress.toInt(), sparts.toLong(), riov.rawAddress.toInt(), rparts.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgSendvR")
private external fun wasiLibcUnixNtoNeutrinoMsgSendvR(p0: Int, p1: Int, p2: Long, p3: Int, p4: Long): Long

public actual fun msgSendvR(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong =
    wasiLibcUnixNtoNeutrinoMsgSendvR(coid.toInt(), siov.rawAddress.toInt(), sparts.toLong(), riov.rawAddress.toInt(), rparts.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgSendvnc")
private external fun wasiLibcUnixNtoNeutrinoMsgSendvnc(p0: Int, p1: Int, p2: Long, p3: Int, p4: Long): Long

public actual fun msgSendvnc(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong =
    wasiLibcUnixNtoNeutrinoMsgSendvnc(coid.toInt(), siov.rawAddress.toInt(), sparts.toLong(), riov.rawAddress.toInt(), rparts.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgSendvncR")
private external fun wasiLibcUnixNtoNeutrinoMsgSendvncR(p0: Int, p1: Int, p2: Long, p3: Int, p4: Long): Long

public actual fun msgSendvncR(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong =
    wasiLibcUnixNtoNeutrinoMsgSendvncR(coid.toInt(), siov.rawAddress.toInt(), sparts.toLong(), riov.rawAddress.toInt(), rparts.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgReceive")
private external fun wasiLibcUnixNtoNeutrinoMsgReceive(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun msgReceive(chid: CInt, msg: MutPtr, bytes: Usize, info: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoMsgReceive(chid.toInt(), msg.rawAddress.toInt(), bytes.toLong(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgReceiveR")
private external fun wasiLibcUnixNtoNeutrinoMsgReceiveR(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun msgReceiveR(chid: CInt, msg: MutPtr, bytes: Usize, info: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoMsgReceiveR(chid.toInt(), msg.rawAddress.toInt(), bytes.toLong(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgReceivev")
private external fun wasiLibcUnixNtoNeutrinoMsgReceivev(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun msgReceivev(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoMsgReceivev(chid.toInt(), iov.rawAddress.toInt(), parts.toLong(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgReceivevR")
private external fun wasiLibcUnixNtoNeutrinoMsgReceivevR(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun msgReceivevR(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoMsgReceivevR(chid.toInt(), iov.rawAddress.toInt(), parts.toLong(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgReceivePulse")
private external fun wasiLibcUnixNtoNeutrinoMsgReceivePulse(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun msgReceivePulse(chid: CInt, pulse: MutPtr, bytes: Usize, info: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoMsgReceivePulse(chid.toInt(), pulse.rawAddress.toInt(), bytes.toLong(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgReceivePulseR")
private external fun wasiLibcUnixNtoNeutrinoMsgReceivePulseR(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun msgReceivePulseR(chid: CInt, pulse: MutPtr, bytes: Usize, info: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoMsgReceivePulseR(chid.toInt(), pulse.rawAddress.toInt(), bytes.toLong(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgReceivePulsev")
private external fun wasiLibcUnixNtoNeutrinoMsgReceivePulsev(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun msgReceivePulsev(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoMsgReceivePulsev(chid.toInt(), iov.rawAddress.toInt(), parts.toLong(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgReceivePulsevR")
private external fun wasiLibcUnixNtoNeutrinoMsgReceivePulsevR(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun msgReceivePulsevR(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoMsgReceivePulsevR(chid.toInt(), iov.rawAddress.toInt(), parts.toLong(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgReply")
private external fun wasiLibcUnixNtoNeutrinoMsgReply(p0: Int, p1: Long, p2: Int, p3: Long): Int

public actual fun msgReply(rcvid: CInt, status: CLong, msg: ConstPtr, bytes: Usize): CInt =
    wasiLibcUnixNtoNeutrinoMsgReply(rcvid.toInt(), status.toLong(), msg.rawAddress.toInt(), bytes.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgReplyR")
private external fun wasiLibcUnixNtoNeutrinoMsgReplyR(p0: Int, p1: Long, p2: Int, p3: Long): Int

public actual fun msgReplyR(rcvid: CInt, status: CLong, msg: ConstPtr, bytes: Usize): CInt =
    wasiLibcUnixNtoNeutrinoMsgReplyR(rcvid.toInt(), status.toLong(), msg.rawAddress.toInt(), bytes.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgReplyv")
private external fun wasiLibcUnixNtoNeutrinoMsgReplyv(p0: Int, p1: Long, p2: Int, p3: Long): Int

public actual fun msgReplyv(rcvid: CInt, status: CLong, iov: ConstPtr, parts: Usize): CInt =
    wasiLibcUnixNtoNeutrinoMsgReplyv(rcvid.toInt(), status.toLong(), iov.rawAddress.toInt(), parts.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgReplyvR")
private external fun wasiLibcUnixNtoNeutrinoMsgReplyvR(p0: Int, p1: Long, p2: Int, p3: Long): Int

public actual fun msgReplyvR(rcvid: CInt, status: CLong, iov: ConstPtr, parts: Usize): CInt =
    wasiLibcUnixNtoNeutrinoMsgReplyvR(rcvid.toInt(), status.toLong(), iov.rawAddress.toInt(), parts.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgReadiov")
private external fun wasiLibcUnixNtoNeutrinoMsgReadiov(p0: Int, p1: Int, p2: Long, p3: Long, p4: Int): Long

public actual fun msgReadiov(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize, flags: CInt): Isize =
    wasiLibcUnixNtoNeutrinoMsgReadiov(rcvid.toInt(), iov.rawAddress.toInt(), parts.toLong(), offset.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgReadiovR")
private external fun wasiLibcUnixNtoNeutrinoMsgReadiovR(p0: Int, p1: Int, p2: Long, p3: Long, p4: Int): Long

public actual fun msgReadiovR(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize, flags: CInt): Isize =
    wasiLibcUnixNtoNeutrinoMsgReadiovR(rcvid.toInt(), iov.rawAddress.toInt(), parts.toLong(), offset.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgRead")
private external fun wasiLibcUnixNtoNeutrinoMsgRead(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun msgRead(rcvid: CInt, msg: MutPtr, bytes: Usize, offset: Usize): Isize =
    wasiLibcUnixNtoNeutrinoMsgRead(rcvid.toInt(), msg.rawAddress.toInt(), bytes.toLong(), offset.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgReadR")
private external fun wasiLibcUnixNtoNeutrinoMsgReadR(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun msgReadR(rcvid: CInt, msg: MutPtr, bytes: Usize, offset: Usize): Isize =
    wasiLibcUnixNtoNeutrinoMsgReadR(rcvid.toInt(), msg.rawAddress.toInt(), bytes.toLong(), offset.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgReadv")
private external fun wasiLibcUnixNtoNeutrinoMsgReadv(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun msgReadv(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize =
    wasiLibcUnixNtoNeutrinoMsgReadv(rcvid.toInt(), iov.rawAddress.toInt(), parts.toLong(), offset.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgReadvR")
private external fun wasiLibcUnixNtoNeutrinoMsgReadvR(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun msgReadvR(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize =
    wasiLibcUnixNtoNeutrinoMsgReadvR(rcvid.toInt(), iov.rawAddress.toInt(), parts.toLong(), offset.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgWrite")
private external fun wasiLibcUnixNtoNeutrinoMsgWrite(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun msgWrite(rcvid: CInt, msg: ConstPtr, bytes: Usize, offset: Usize): Isize =
    wasiLibcUnixNtoNeutrinoMsgWrite(rcvid.toInt(), msg.rawAddress.toInt(), bytes.toLong(), offset.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgWriteR")
private external fun wasiLibcUnixNtoNeutrinoMsgWriteR(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun msgWriteR(rcvid: CInt, msg: ConstPtr, bytes: Usize, offset: Usize): Isize =
    wasiLibcUnixNtoNeutrinoMsgWriteR(rcvid.toInt(), msg.rawAddress.toInt(), bytes.toLong(), offset.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgWritev")
private external fun wasiLibcUnixNtoNeutrinoMsgWritev(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun msgWritev(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize =
    wasiLibcUnixNtoNeutrinoMsgWritev(rcvid.toInt(), iov.rawAddress.toInt(), parts.toLong(), offset.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgWritevR")
private external fun wasiLibcUnixNtoNeutrinoMsgWritevR(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun msgWritevR(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize =
    wasiLibcUnixNtoNeutrinoMsgWritevR(rcvid.toInt(), iov.rawAddress.toInt(), parts.toLong(), offset.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgSendPulse")
private external fun wasiLibcUnixNtoNeutrinoMsgSendPulse(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun msgSendPulse(coid: CInt, priority: CInt, code: CInt, value: CInt): CInt =
    wasiLibcUnixNtoNeutrinoMsgSendPulse(coid.toInt(), priority.toInt(), code.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgSendPulseR")
private external fun wasiLibcUnixNtoNeutrinoMsgSendPulseR(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun msgSendPulseR(coid: CInt, priority: CInt, code: CInt, value: CInt): CInt =
    wasiLibcUnixNtoNeutrinoMsgSendPulseR(coid.toInt(), priority.toInt(), code.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgSendPulsePtr")
private external fun wasiLibcUnixNtoNeutrinoMsgSendPulsePtr(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun msgSendPulsePtr(coid: CInt, priority: CInt, code: CInt, value: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoMsgSendPulsePtr(coid.toInt(), priority.toInt(), code.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgSendPulsePtrR")
private external fun wasiLibcUnixNtoNeutrinoMsgSendPulsePtrR(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun msgSendPulsePtrR(coid: CInt, priority: CInt, code: CInt, value: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoMsgSendPulsePtrR(coid.toInt(), priority.toInt(), code.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgDeliverEvent")
private external fun wasiLibcUnixNtoNeutrinoMsgDeliverEvent(p0: Int, p1: Int): Int

public actual fun msgDeliverEvent(rcvid: CInt, event: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoMsgDeliverEvent(rcvid.toInt(), event.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgDeliverEventR")
private external fun wasiLibcUnixNtoNeutrinoMsgDeliverEventR(p0: Int, p1: Int): Int

public actual fun msgDeliverEventR(rcvid: CInt, event: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoMsgDeliverEventR(rcvid.toInt(), event.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgVerifyEvent")
private external fun wasiLibcUnixNtoNeutrinoMsgVerifyEvent(p0: Int, p1: Int): Int

public actual fun msgVerifyEvent(rcvid: CInt, event: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoMsgVerifyEvent(rcvid.toInt(), event.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgVerifyEventR")
private external fun wasiLibcUnixNtoNeutrinoMsgVerifyEventR(p0: Int, p1: Int): Int

public actual fun msgVerifyEventR(rcvid: CInt, event: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoMsgVerifyEventR(rcvid.toInt(), event.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgRegisterEvent")
private external fun wasiLibcUnixNtoNeutrinoMsgRegisterEvent(p0: Int, p1: Int): Int

public actual fun msgRegisterEvent(event: MutPtr, coid: CInt): CInt =
    wasiLibcUnixNtoNeutrinoMsgRegisterEvent(event.rawAddress.toInt(), coid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgRegisterEventR")
private external fun wasiLibcUnixNtoNeutrinoMsgRegisterEventR(p0: Int, p1: Int): Int

public actual fun msgRegisterEventR(event: MutPtr, coid: CInt): CInt =
    wasiLibcUnixNtoNeutrinoMsgRegisterEventR(event.rawAddress.toInt(), coid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgUnregisterEvent")
private external fun wasiLibcUnixNtoNeutrinoMsgUnregisterEvent(p0: Int): Int

public actual fun msgUnregisterEvent(event: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoMsgUnregisterEvent(event.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgUnregisterEventR")
private external fun wasiLibcUnixNtoNeutrinoMsgUnregisterEventR(p0: Int): Int

public actual fun msgUnregisterEventR(event: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoMsgUnregisterEventR(event.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgInfo")
private external fun wasiLibcUnixNtoNeutrinoMsgInfo(p0: Int, p1: Int): Int

public actual fun msgInfo(rcvid: CInt, info: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoMsgInfo(rcvid.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgInfoR")
private external fun wasiLibcUnixNtoNeutrinoMsgInfoR(p0: Int, p1: Int): Int

public actual fun msgInfoR(rcvid: CInt, info: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoMsgInfoR(rcvid.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgKeyData")
private external fun wasiLibcUnixNtoNeutrinoMsgKeyData(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun msgKeyData(rcvid: CInt, oper: CInt, key: UInt, newkey: MutPtr, iov: ConstPtr, parts: CInt): CInt =
    wasiLibcUnixNtoNeutrinoMsgKeyData(rcvid.toInt(), oper.toInt(), key.toInt(), newkey.rawAddress.toInt(), iov.rawAddress.toInt(), parts.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgKeyDataR")
private external fun wasiLibcUnixNtoNeutrinoMsgKeyDataR(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun msgKeyDataR(rcvid: CInt, oper: CInt, key: UInt, newkey: MutPtr, iov: ConstPtr, parts: CInt): CInt =
    wasiLibcUnixNtoNeutrinoMsgKeyDataR(rcvid.toInt(), oper.toInt(), key.toInt(), newkey.rawAddress.toInt(), iov.rawAddress.toInt(), parts.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgError")
private external fun wasiLibcUnixNtoNeutrinoMsgError(p0: Int, p1: Int): Int

public actual fun msgError(rcvid: CInt, err: CInt): CInt =
    wasiLibcUnixNtoNeutrinoMsgError(rcvid.toInt(), err.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgErrorR")
private external fun wasiLibcUnixNtoNeutrinoMsgErrorR(p0: Int, p1: Int): Int

public actual fun msgErrorR(rcvid: CInt, err: CInt): CInt =
    wasiLibcUnixNtoNeutrinoMsgErrorR(rcvid.toInt(), err.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgCurrent")
private external fun wasiLibcUnixNtoNeutrinoMsgCurrent(p0: Int): Int

public actual fun msgCurrent(rcvid: CInt): CInt =
    wasiLibcUnixNtoNeutrinoMsgCurrent(rcvid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgCurrentR")
private external fun wasiLibcUnixNtoNeutrinoMsgCurrentR(p0: Int): Int

public actual fun msgCurrentR(rcvid: CInt): CInt =
    wasiLibcUnixNtoNeutrinoMsgCurrentR(rcvid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgSendAsyncGbl")
private external fun wasiLibcUnixNtoNeutrinoMsgSendAsyncGbl(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun msgSendAsyncGbl(coid: CInt, smsg: ConstPtr, sbytes: Usize, msgPrio: CUint): CInt =
    wasiLibcUnixNtoNeutrinoMsgSendAsyncGbl(coid.toInt(), smsg.rawAddress.toInt(), sbytes.toLong(), msgPrio.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgSendAsync")
private external fun wasiLibcUnixNtoNeutrinoMsgSendAsync(p0: Int): Int

public actual fun msgSendAsync(coid: CInt): CInt =
    wasiLibcUnixNtoNeutrinoMsgSendAsync(coid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgReceiveAsyncGbl")
private external fun wasiLibcUnixNtoNeutrinoMsgReceiveAsyncGbl(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Int

public actual fun msgReceiveAsyncGbl(chid: CInt, rmsg: MutPtr, rbytes: Usize, info: MutPtr, coid: CInt): CInt =
    wasiLibcUnixNtoNeutrinoMsgReceiveAsyncGbl(chid.toInt(), rmsg.rawAddress.toInt(), rbytes.toLong(), info.rawAddress.toInt(), coid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgReceiveAsync")
private external fun wasiLibcUnixNtoNeutrinoMsgReceiveAsync(p0: Int, p1: Int, p2: Int): Int

public actual fun msgReceiveAsync(chid: CInt, iov: ConstPtr, parts: CUint): CInt =
    wasiLibcUnixNtoNeutrinoMsgReceiveAsync(chid.toInt(), iov.rawAddress.toInt(), parts.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgPause")
private external fun wasiLibcUnixNtoNeutrinoMsgPause(p0: Int, p1: Int): Int

public actual fun msgPause(rcvid: CInt, cookie: CUint): CInt =
    wasiLibcUnixNtoNeutrinoMsgPause(rcvid.toInt(), cookie.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoMsgPauseR")
private external fun wasiLibcUnixNtoNeutrinoMsgPauseR(p0: Int, p1: Int): Int

public actual fun msgPauseR(rcvid: CInt, cookie: CUint): CInt =
    wasiLibcUnixNtoNeutrinoMsgPauseR(rcvid.toInt(), cookie.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSignalKill")
private external fun wasiLibcUnixNtoNeutrinoSignalKill(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun signalKill(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: CInt): CInt =
    wasiLibcUnixNtoNeutrinoSignalKill(nd.toInt(), pid, tid.toInt(), signo.toInt(), code.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSignalKillR")
private external fun wasiLibcUnixNtoNeutrinoSignalKillR(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun signalKillR(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: CInt): CInt =
    wasiLibcUnixNtoNeutrinoSignalKillR(nd.toInt(), pid, tid.toInt(), signo.toInt(), code.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSignalKillSigval")
private external fun wasiLibcUnixNtoNeutrinoSignalKillSigval(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun signalKillSigval(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoSignalKillSigval(nd.toInt(), pid, tid.toInt(), signo.toInt(), code.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSignalKillSigvalR")
private external fun wasiLibcUnixNtoNeutrinoSignalKillSigvalR(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun signalKillSigvalR(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoSignalKillSigvalR(nd.toInt(), pid, tid.toInt(), signo.toInt(), code.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSignalReturn")
private external fun wasiLibcUnixNtoNeutrinoSignalReturn(p0: Int): Int

public actual fun signalReturn(info: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSignalReturn(info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSignalFault")
private external fun wasiLibcUnixNtoNeutrinoSignalFault(p0: Int, p1: Int, p2: Long): Int

public actual fun signalFault(sigcode: CUint, regs: MutPtr, refaddr: Usize): CInt =
    wasiLibcUnixNtoNeutrinoSignalFault(sigcode.toInt(), regs.rawAddress.toInt(), refaddr.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSignalAction")
private external fun wasiLibcUnixNtoNeutrinoSignalAction(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun signalAction(pid: PidT, sigstub: CFnPtr, signo: CInt, act: ConstPtr, oact: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSignalAction(pid, sigstub.rawAddress.toInt(), signo.toInt(), act.rawAddress.toInt(), oact.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSignalActionR")
private external fun wasiLibcUnixNtoNeutrinoSignalActionR(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun signalActionR(pid: PidT, sigstub: CFnPtr, signo: CInt, act: ConstPtr, oact: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSignalActionR(pid, sigstub.rawAddress.toInt(), signo.toInt(), act.rawAddress.toInt(), oact.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSignalProcmask")
private external fun wasiLibcUnixNtoNeutrinoSignalProcmask(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun signalProcmask(pid: PidT, tid: CInt, how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSignalProcmask(pid, tid.toInt(), how.toInt(), set.rawAddress.toInt(), oldset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSignalProcmaskR")
private external fun wasiLibcUnixNtoNeutrinoSignalProcmaskR(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun signalProcmaskR(pid: PidT, tid: CInt, how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSignalProcmaskR(pid, tid.toInt(), how.toInt(), set.rawAddress.toInt(), oldset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSignalSuspend")
private external fun wasiLibcUnixNtoNeutrinoSignalSuspend(p0: Int): Int

public actual fun signalSuspend(set: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoSignalSuspend(set.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSignalSuspendR")
private external fun wasiLibcUnixNtoNeutrinoSignalSuspendR(p0: Int): Int

public actual fun signalSuspendR(set: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoSignalSuspendR(set.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSignalWaitinfo")
private external fun wasiLibcUnixNtoNeutrinoSignalWaitinfo(p0: Int, p1: Int): Int

public actual fun signalWaitinfo(set: ConstPtr, info: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSignalWaitinfo(set.rawAddress.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSignalWaitinfoR")
private external fun wasiLibcUnixNtoNeutrinoSignalWaitinfoR(p0: Int, p1: Int): Int

public actual fun signalWaitinfoR(set: ConstPtr, info: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSignalWaitinfoR(set.rawAddress.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSignalWaitinfoMask")
private external fun wasiLibcUnixNtoNeutrinoSignalWaitinfoMask(p0: Int, p1: Int, p2: Int): Int

public actual fun signalWaitinfoMask(set: ConstPtr, info: MutPtr, mask: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoSignalWaitinfoMask(set.rawAddress.toInt(), info.rawAddress.toInt(), mask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSignalWaitinfoMaskR")
private external fun wasiLibcUnixNtoNeutrinoSignalWaitinfoMaskR(p0: Int, p1: Int, p2: Int): Int

public actual fun signalWaitinfoMaskR(set: ConstPtr, info: MutPtr, mask: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoSignalWaitinfoMaskR(set.rawAddress.toInt(), info.rawAddress.toInt(), mask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoThreadCreate")
private external fun wasiLibcUnixNtoNeutrinoThreadCreate(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun threadCreate(pid: PidT, func: CFnPtr, arg: MutPtr, attr: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoThreadCreate(pid, func.rawAddress.toInt(), arg.rawAddress.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoThreadCreateR")
private external fun wasiLibcUnixNtoNeutrinoThreadCreateR(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun threadCreateR(pid: PidT, func: CFnPtr, arg: MutPtr, attr: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoThreadCreateR(pid, func.rawAddress.toInt(), arg.rawAddress.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoThreadDestroy")
private external fun wasiLibcUnixNtoNeutrinoThreadDestroy(p0: Int, p1: Int, p2: Int): Int

public actual fun threadDestroy(tid: CInt, priority: CInt, status: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoThreadDestroy(tid.toInt(), priority.toInt(), status.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoThreadDestroyR")
private external fun wasiLibcUnixNtoNeutrinoThreadDestroyR(p0: Int, p1: Int, p2: Int): Int

public actual fun threadDestroyR(tid: CInt, priority: CInt, status: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoThreadDestroyR(tid.toInt(), priority.toInt(), status.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoThreadDetach")
private external fun wasiLibcUnixNtoNeutrinoThreadDetach(p0: Int): Int

public actual fun threadDetach(tid: CInt): CInt =
    wasiLibcUnixNtoNeutrinoThreadDetach(tid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoThreadDetachR")
private external fun wasiLibcUnixNtoNeutrinoThreadDetachR(p0: Int): Int

public actual fun threadDetachR(tid: CInt): CInt =
    wasiLibcUnixNtoNeutrinoThreadDetachR(tid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoThreadJoin")
private external fun wasiLibcUnixNtoNeutrinoThreadJoin(p0: Int, p1: Int): Int

public actual fun threadJoin(tid: CInt, status: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoThreadJoin(tid.toInt(), status.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoThreadJoinR")
private external fun wasiLibcUnixNtoNeutrinoThreadJoinR(p0: Int, p1: Int): Int

public actual fun threadJoinR(tid: CInt, status: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoThreadJoinR(tid.toInt(), status.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoThreadCancel")
private external fun wasiLibcUnixNtoNeutrinoThreadCancel(p0: Int, p1: Int): Int

public actual fun threadCancel(tid: CInt, canstub: CFnPtr): CInt =
    wasiLibcUnixNtoNeutrinoThreadCancel(tid.toInt(), canstub.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoThreadCancelR")
private external fun wasiLibcUnixNtoNeutrinoThreadCancelR(p0: Int, p1: Int): Int

public actual fun threadCancelR(tid: CInt, canstub: CFnPtr): CInt =
    wasiLibcUnixNtoNeutrinoThreadCancelR(tid.toInt(), canstub.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoThreadCtl")
private external fun wasiLibcUnixNtoNeutrinoThreadCtl(p0: Int, p1: Int): Int

public actual fun threadCtl(cmd: CInt, data: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoThreadCtl(cmd.toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoThreadCtlR")
private external fun wasiLibcUnixNtoNeutrinoThreadCtlR(p0: Int, p1: Int): Int

public actual fun threadCtlR(cmd: CInt, data: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoThreadCtlR(cmd.toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoThreadCtlExt")
private external fun wasiLibcUnixNtoNeutrinoThreadCtlExt(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun threadCtlExt(pid: PidT, tid: CInt, cmd: CInt, data: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoThreadCtlExt(pid, tid.toInt(), cmd.toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoThreadCtlExtR")
private external fun wasiLibcUnixNtoNeutrinoThreadCtlExtR(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun threadCtlExtR(pid: PidT, tid: CInt, cmd: CInt, data: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoThreadCtlExtR(pid, tid.toInt(), cmd.toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoInterruptHookTrace")
private external fun wasiLibcUnixNtoNeutrinoInterruptHookTrace(p0: Int, p1: Int): Int

public actual fun interruptHookTrace(handler: CFnPtr?, flags: CUint): CInt =
    wasiLibcUnixNtoNeutrinoInterruptHookTrace((handler?.rawAddress ?: 0L).toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoInterruptHookIdle")
private external fun wasiLibcUnixNtoNeutrinoInterruptHookIdle(p0: Int, p1: Int): Int

public actual fun interruptHookIdle(handler: CFnPtr?, flags: CUint): CInt =
    wasiLibcUnixNtoNeutrinoInterruptHookIdle((handler?.rawAddress ?: 0L).toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoInterruptHookIdle2")
private external fun wasiLibcUnixNtoNeutrinoInterruptHookIdle2(p0: Int, p1: Int): Int

public actual fun interruptHookIdle2(handler: CFnPtr?, flags: CUint): CInt =
    wasiLibcUnixNtoNeutrinoInterruptHookIdle2((handler?.rawAddress ?: 0L).toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoInterruptHookOverdriveEvent")
private external fun wasiLibcUnixNtoNeutrinoInterruptHookOverdriveEvent(p0: Int, p1: Int): Int

public actual fun interruptHookOverdriveEvent(event: ConstPtr, flags: CUint): CInt =
    wasiLibcUnixNtoNeutrinoInterruptHookOverdriveEvent(event.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoInterruptAttachEvent")
private external fun wasiLibcUnixNtoNeutrinoInterruptAttachEvent(p0: Int, p1: Int, p2: Int): Int

public actual fun interruptAttachEvent(intr: CInt, event: ConstPtr, flags: CUint): CInt =
    wasiLibcUnixNtoNeutrinoInterruptAttachEvent(intr.toInt(), event.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoInterruptAttachEventR")
private external fun wasiLibcUnixNtoNeutrinoInterruptAttachEventR(p0: Int, p1: Int, p2: Int): Int

public actual fun interruptAttachEventR(intr: CInt, event: ConstPtr, flags: CUint): CInt =
    wasiLibcUnixNtoNeutrinoInterruptAttachEventR(intr.toInt(), event.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoInterruptAttach")
private external fun wasiLibcUnixNtoNeutrinoInterruptAttach(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun interruptAttach(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    wasiLibcUnixNtoNeutrinoInterruptAttach(intr.toInt(), (handler?.rawAddress ?: 0L).toInt(), area.rawAddress.toInt(), size.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoInterruptAttachR")
private external fun wasiLibcUnixNtoNeutrinoInterruptAttachR(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun interruptAttachR(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    wasiLibcUnixNtoNeutrinoInterruptAttachR(intr.toInt(), (handler?.rawAddress ?: 0L).toInt(), area.rawAddress.toInt(), size.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoInterruptAttachArray")
private external fun wasiLibcUnixNtoNeutrinoInterruptAttachArray(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun interruptAttachArray(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    wasiLibcUnixNtoNeutrinoInterruptAttachArray(intr.toInt(), (handler?.rawAddress ?: 0L).toInt(), area.rawAddress.toInt(), size.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoInterruptAttachArrayR")
private external fun wasiLibcUnixNtoNeutrinoInterruptAttachArrayR(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun interruptAttachArrayR(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    wasiLibcUnixNtoNeutrinoInterruptAttachArrayR(intr.toInt(), (handler?.rawAddress ?: 0L).toInt(), area.rawAddress.toInt(), size.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoInterruptDetach")
private external fun wasiLibcUnixNtoNeutrinoInterruptDetach(p0: Int): Int

public actual fun interruptDetach(id: CInt): CInt =
    wasiLibcUnixNtoNeutrinoInterruptDetach(id.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoInterruptDetachR")
private external fun wasiLibcUnixNtoNeutrinoInterruptDetachR(p0: Int): Int

public actual fun interruptDetachR(id: CInt): CInt =
    wasiLibcUnixNtoNeutrinoInterruptDetachR(id.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoInterruptWait")
private external fun wasiLibcUnixNtoNeutrinoInterruptWait(p0: Int, p1: Int): Int

public actual fun interruptWait(flags: CInt, timeout: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoInterruptWait(flags.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoInterruptWaitR")
private external fun wasiLibcUnixNtoNeutrinoInterruptWaitR(p0: Int, p1: Int): Int

public actual fun interruptWaitR(flags: CInt, timeout: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoInterruptWaitR(flags.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoInterruptCharacteristic")
private external fun wasiLibcUnixNtoNeutrinoInterruptCharacteristic(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun interruptCharacteristic(type: CInt, id: CInt, new: MutPtr, old: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoInterruptCharacteristic(type.toInt(), id.toInt(), new.rawAddress.toInt(), old.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoInterruptCharacteristicR")
private external fun wasiLibcUnixNtoNeutrinoInterruptCharacteristicR(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun interruptCharacteristicR(type: CInt, id: CInt, new: MutPtr, old: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoInterruptCharacteristicR(type.toInt(), id.toInt(), new.rawAddress.toInt(), old.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSchedGet")
private external fun wasiLibcUnixNtoNeutrinoSchedGet(p0: Int, p1: Int, p2: Int): Int

public actual fun schedGet(pid: PidT, tid: CInt, param: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSchedGet(pid, tid.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSchedGetR")
private external fun wasiLibcUnixNtoNeutrinoSchedGetR(p0: Int, p1: Int, p2: Int): Int

public actual fun schedGetR(pid: PidT, tid: CInt, param: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSchedGetR(pid, tid.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSchedGetCpuNum")
private external fun wasiLibcUnixNtoNeutrinoSchedGetCpuNum(): Int

public actual fun schedGetCpuNum(): CUint =
    wasiLibcUnixNtoNeutrinoSchedGetCpuNum().toCUint()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSchedSet")
private external fun wasiLibcUnixNtoNeutrinoSchedSet(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun schedSet(pid: PidT, tid: CInt, algorithm: CInt, param: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoSchedSet(pid, tid.toInt(), algorithm.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSchedSetR")
private external fun wasiLibcUnixNtoNeutrinoSchedSetR(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun schedSetR(pid: PidT, tid: CInt, algorithm: CInt, param: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoSchedSetR(pid, tid.toInt(), algorithm.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSchedInfo")
private external fun wasiLibcUnixNtoNeutrinoSchedInfo(p0: Int, p1: Int, p2: Int): Int

public actual fun schedInfo(pid: PidT, algorithm: CInt, info: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSchedInfo(pid, algorithm.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSchedInfoR")
private external fun wasiLibcUnixNtoNeutrinoSchedInfoR(p0: Int, p1: Int, p2: Int): Int

public actual fun schedInfoR(pid: PidT, algorithm: CInt, info: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSchedInfoR(pid, algorithm.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSchedYield")
private external fun wasiLibcUnixNtoNeutrinoSchedYield(): Int

public actual fun schedYield(): CInt =
    wasiLibcUnixNtoNeutrinoSchedYield().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSchedYieldR")
private external fun wasiLibcUnixNtoNeutrinoSchedYieldR(): Int

public actual fun schedYieldR(): CInt =
    wasiLibcUnixNtoNeutrinoSchedYieldR().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSchedCtl")
private external fun wasiLibcUnixNtoNeutrinoSchedCtl(p0: Int, p1: Int, p2: Long): Int

public actual fun schedCtl(cmd: CInt, data: MutPtr, length: Usize): CInt =
    wasiLibcUnixNtoNeutrinoSchedCtl(cmd.toInt(), data.rawAddress.toInt(), length.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSchedCtlR")
private external fun wasiLibcUnixNtoNeutrinoSchedCtlR(p0: Int, p1: Int, p2: Long): Int

public actual fun schedCtlR(cmd: CInt, data: MutPtr, length: Usize): CInt =
    wasiLibcUnixNtoNeutrinoSchedCtlR(cmd.toInt(), data.rawAddress.toInt(), length.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSchedJobCreate")
private external fun wasiLibcUnixNtoNeutrinoSchedJobCreate(p0: Int): Int

public actual fun schedJobCreate(job: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSchedJobCreate(job.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSchedJobCreateR")
private external fun wasiLibcUnixNtoNeutrinoSchedJobCreateR(p0: Int): Int

public actual fun schedJobCreateR(job: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSchedJobCreateR(job.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSchedJobDestroy")
private external fun wasiLibcUnixNtoNeutrinoSchedJobDestroy(p0: Int): Int

public actual fun schedJobDestroy(job: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSchedJobDestroy(job.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSchedJobDestroyR")
private external fun wasiLibcUnixNtoNeutrinoSchedJobDestroyR(p0: Int): Int

public actual fun schedJobDestroyR(job: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSchedJobDestroyR(job.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSchedWaypoint")
private external fun wasiLibcUnixNtoNeutrinoSchedWaypoint(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun schedWaypoint(job: MutPtr, new: ConstPtr, max: ConstPtr, old: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSchedWaypoint(job.rawAddress.toInt(), new.rawAddress.toInt(), max.rawAddress.toInt(), old.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSchedWaypointR")
private external fun wasiLibcUnixNtoNeutrinoSchedWaypointR(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun schedWaypointR(job: MutPtr, new: ConstPtr, max: ConstPtr, old: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSchedWaypointR(job.rawAddress.toInt(), new.rawAddress.toInt(), max.rawAddress.toInt(), old.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoTimerCreate")
private external fun wasiLibcUnixNtoNeutrinoTimerCreate(p0: Int, p1: Int): Int

public actual fun timerCreate(id: ClockidT, notify: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoTimerCreate(id.toInt(), notify.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoTimerCreateR")
private external fun wasiLibcUnixNtoNeutrinoTimerCreateR(p0: Int, p1: Int): Int

public actual fun timerCreateR(id: ClockidT, notify: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoTimerCreateR(id.toInt(), notify.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoTimerDestroy")
private external fun wasiLibcUnixNtoNeutrinoTimerDestroy(p0: Int): Int

public actual fun timerDestroy(id: TimerT): CInt =
    wasiLibcUnixNtoNeutrinoTimerDestroy(id.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoTimerDestroyR")
private external fun wasiLibcUnixNtoNeutrinoTimerDestroyR(p0: Int): Int

public actual fun timerDestroyR(id: TimerT): CInt =
    wasiLibcUnixNtoNeutrinoTimerDestroyR(id.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoTimerSettime")
private external fun wasiLibcUnixNtoNeutrinoTimerSettime(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun timerSettime(id: TimerT, flags: CInt, itime: ConstPtr, oitime: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoTimerSettime(id.toInt(), flags.toInt(), itime.rawAddress.toInt(), oitime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoTimerSettimeR")
private external fun wasiLibcUnixNtoNeutrinoTimerSettimeR(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun timerSettimeR(id: TimerT, flags: CInt, itime: ConstPtr, oitime: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoTimerSettimeR(id.toInt(), flags.toInt(), itime.rawAddress.toInt(), oitime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoTimerInfo")
private external fun wasiLibcUnixNtoNeutrinoTimerInfo(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun timerInfo(pid: PidT, id: TimerT, flags: CInt, info: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoTimerInfo(pid, id.toInt(), flags.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoTimerInfoR")
private external fun wasiLibcUnixNtoNeutrinoTimerInfoR(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun timerInfoR(pid: PidT, id: TimerT, flags: CInt, info: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoTimerInfoR(pid, id.toInt(), flags.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoTimerAlarm")
private external fun wasiLibcUnixNtoNeutrinoTimerAlarm(p0: Int, p1: Int, p2: Int): Int

public actual fun timerAlarm(id: ClockidT, itime: ConstPtr, otime: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoTimerAlarm(id.toInt(), itime.rawAddress.toInt(), otime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoTimerAlarmR")
private external fun wasiLibcUnixNtoNeutrinoTimerAlarmR(p0: Int, p1: Int, p2: Int): Int

public actual fun timerAlarmR(id: ClockidT, itime: ConstPtr, otime: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoTimerAlarmR(id.toInt(), itime.rawAddress.toInt(), otime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoTimerTimeout")
private external fun wasiLibcUnixNtoNeutrinoTimerTimeout(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun timerTimeout(id: ClockidT, flags: CInt, notify: ConstPtr, ntime: ConstPtr, otime: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoTimerTimeout(id.toInt(), flags.toInt(), notify.rawAddress.toInt(), ntime.rawAddress.toInt(), otime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoTimerTimeoutR")
private external fun wasiLibcUnixNtoNeutrinoTimerTimeoutR(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun timerTimeoutR(id: ClockidT, flags: CInt, notify: ConstPtr, ntime: ConstPtr, otime: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoTimerTimeoutR(id.toInt(), flags.toInt(), notify.rawAddress.toInt(), ntime.rawAddress.toInt(), otime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSyncTypeCreate")
private external fun wasiLibcUnixNtoNeutrinoSyncTypeCreate(p0: Int, p1: Int, p2: Int): Int

public actual fun syncTypeCreate(type: CUint, sync: MutPtr, attr: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoSyncTypeCreate(type.toInt(), sync.rawAddress.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSyncTypeCreateR")
private external fun wasiLibcUnixNtoNeutrinoSyncTypeCreateR(p0: Int, p1: Int, p2: Int): Int

public actual fun syncTypeCreateR(type: CUint, sync: MutPtr, attr: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoSyncTypeCreateR(type.toInt(), sync.rawAddress.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSyncDestroy")
private external fun wasiLibcUnixNtoNeutrinoSyncDestroy(p0: Int): Int

public actual fun syncDestroy(sync: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSyncDestroy(sync.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSyncDestroyR")
private external fun wasiLibcUnixNtoNeutrinoSyncDestroyR(p0: Int): Int

public actual fun syncDestroyR(sync: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSyncDestroyR(sync.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSyncCtl")
private external fun wasiLibcUnixNtoNeutrinoSyncCtl(p0: Int, p1: Int, p2: Int): Int

public actual fun syncCtl(cmd: CInt, sync: MutPtr, data: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSyncCtl(cmd.toInt(), sync.rawAddress.toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSyncCtlR")
private external fun wasiLibcUnixNtoNeutrinoSyncCtlR(p0: Int, p1: Int, p2: Int): Int

public actual fun syncCtlR(cmd: CInt, sync: MutPtr, data: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSyncCtlR(cmd.toInt(), sync.rawAddress.toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSyncMutexEvent")
private external fun wasiLibcUnixNtoNeutrinoSyncMutexEvent(p0: Int, p1: Int): Int

public actual fun syncMutexEvent(sync: MutPtr, event: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoSyncMutexEvent(sync.rawAddress.toInt(), event.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSyncMutexEventR")
private external fun wasiLibcUnixNtoNeutrinoSyncMutexEventR(p0: Int, p1: Int): Int

public actual fun syncMutexEventR(sync: MutPtr, event: ConstPtr): CInt =
    wasiLibcUnixNtoNeutrinoSyncMutexEventR(sync.rawAddress.toInt(), event.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSyncMutexLock")
private external fun wasiLibcUnixNtoNeutrinoSyncMutexLock(p0: Int): Int

public actual fun syncMutexLock(sync: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSyncMutexLock(sync.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSyncMutexLockR")
private external fun wasiLibcUnixNtoNeutrinoSyncMutexLockR(p0: Int): Int

public actual fun syncMutexLockR(sync: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSyncMutexLockR(sync.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSyncMutexUnlock")
private external fun wasiLibcUnixNtoNeutrinoSyncMutexUnlock(p0: Int): Int

public actual fun syncMutexUnlock(sync: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSyncMutexUnlock(sync.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSyncMutexUnlockR")
private external fun wasiLibcUnixNtoNeutrinoSyncMutexUnlockR(p0: Int): Int

public actual fun syncMutexUnlockR(sync: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSyncMutexUnlockR(sync.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSyncMutexRevive")
private external fun wasiLibcUnixNtoNeutrinoSyncMutexRevive(p0: Int): Int

public actual fun syncMutexRevive(sync: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSyncMutexRevive(sync.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSyncMutexReviveR")
private external fun wasiLibcUnixNtoNeutrinoSyncMutexReviveR(p0: Int): Int

public actual fun syncMutexReviveR(sync: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSyncMutexReviveR(sync.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSyncCondvarWait")
private external fun wasiLibcUnixNtoNeutrinoSyncCondvarWait(p0: Int, p1: Int): Int

public actual fun syncCondvarWait(sync: MutPtr, mutex: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSyncCondvarWait(sync.rawAddress.toInt(), mutex.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSyncCondvarWaitR")
private external fun wasiLibcUnixNtoNeutrinoSyncCondvarWaitR(p0: Int, p1: Int): Int

public actual fun syncCondvarWaitR(sync: MutPtr, mutex: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSyncCondvarWaitR(sync.rawAddress.toInt(), mutex.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSyncCondvarSignal")
private external fun wasiLibcUnixNtoNeutrinoSyncCondvarSignal(p0: Int, p1: Int): Int

public actual fun syncCondvarSignal(sync: MutPtr, all: CInt): CInt =
    wasiLibcUnixNtoNeutrinoSyncCondvarSignal(sync.rawAddress.toInt(), all.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSyncCondvarSignalR")
private external fun wasiLibcUnixNtoNeutrinoSyncCondvarSignalR(p0: Int, p1: Int): Int

public actual fun syncCondvarSignalR(sync: MutPtr, all: CInt): CInt =
    wasiLibcUnixNtoNeutrinoSyncCondvarSignalR(sync.rawAddress.toInt(), all.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSyncSemPost")
private external fun wasiLibcUnixNtoNeutrinoSyncSemPost(p0: Int): Int

public actual fun syncSemPost(sync: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSyncSemPost(sync.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSyncSemPostR")
private external fun wasiLibcUnixNtoNeutrinoSyncSemPostR(p0: Int): Int

public actual fun syncSemPostR(sync: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoSyncSemPostR(sync.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSyncSemWait")
private external fun wasiLibcUnixNtoNeutrinoSyncSemWait(p0: Int, p1: Int): Int

public actual fun syncSemWait(sync: MutPtr, tryto: CInt): CInt =
    wasiLibcUnixNtoNeutrinoSyncSemWait(sync.rawAddress.toInt(), tryto.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoSyncSemWaitR")
private external fun wasiLibcUnixNtoNeutrinoSyncSemWaitR(p0: Int, p1: Int): Int

public actual fun syncSemWaitR(sync: MutPtr, tryto: CInt): CInt =
    wasiLibcUnixNtoNeutrinoSyncSemWaitR(sync.rawAddress.toInt(), tryto.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoClockTime")
private external fun wasiLibcUnixNtoNeutrinoClockTime(p0: Int, p1: Int, p2: Int): Int

public actual fun clockTime(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoClockTime(id.toInt(), new.rawAddress.toInt(), old.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoClockTimeR")
private external fun wasiLibcUnixNtoNeutrinoClockTimeR(p0: Int, p1: Int, p2: Int): Int

public actual fun clockTimeR(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoClockTimeR(id.toInt(), new.rawAddress.toInt(), old.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoClockAdjust")
private external fun wasiLibcUnixNtoNeutrinoClockAdjust(p0: Int, p1: Int, p2: Int): Int

public actual fun clockAdjust(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoClockAdjust(id.toInt(), new.rawAddress.toInt(), old.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoClockAdjustR")
private external fun wasiLibcUnixNtoNeutrinoClockAdjustR(p0: Int, p1: Int, p2: Int): Int

public actual fun clockAdjustR(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    wasiLibcUnixNtoNeutrinoClockAdjustR(id.toInt(), new.rawAddress.toInt(), old.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoClockPeriod")
private external fun wasiLibcUnixNtoNeutrinoClockPeriod(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun clockPeriod(id: ClockidT, new: ConstPtr, old: MutPtr, reserved: CInt): CInt =
    wasiLibcUnixNtoNeutrinoClockPeriod(id.toInt(), new.rawAddress.toInt(), old.rawAddress.toInt(), reserved.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoClockPeriodR")
private external fun wasiLibcUnixNtoNeutrinoClockPeriodR(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun clockPeriodR(id: ClockidT, new: ConstPtr, old: MutPtr, reserved: CInt): CInt =
    wasiLibcUnixNtoNeutrinoClockPeriodR(id.toInt(), new.rawAddress.toInt(), old.rawAddress.toInt(), reserved.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoClockId")
private external fun wasiLibcUnixNtoNeutrinoClockId(p0: Int, p1: Int): Int

public actual fun clockId(pid: PidT, tid: CInt): CInt =
    wasiLibcUnixNtoNeutrinoClockId(pid, tid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoClockIdR")
private external fun wasiLibcUnixNtoNeutrinoClockIdR(p0: Int, p1: Int): Int

public actual fun clockIdR(pid: PidT, tid: CInt): CInt =
    wasiLibcUnixNtoNeutrinoClockIdR(pid, tid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoInterruptMask")
private external fun wasiLibcUnixNtoNeutrinoInterruptMask(p0: Int, p1: Int): Int

public actual fun interruptMask(intr: CInt, id: CInt): CInt =
    wasiLibcUnixNtoNeutrinoInterruptMask(intr.toInt(), id.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNeutrinoInterruptUnmask")
private external fun wasiLibcUnixNtoNeutrinoInterruptUnmask(p0: Int, p1: Int): Int

public actual fun interruptUnmask(intr: CInt, id: CInt): CInt =
    wasiLibcUnixNtoNeutrinoInterruptUnmask(intr.toInt(), id.toInt()).toCInt()
