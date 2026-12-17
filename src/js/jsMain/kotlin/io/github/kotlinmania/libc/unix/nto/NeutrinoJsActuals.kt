@file:OptIn(ExperimentalUnsignedTypes::class)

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

private val unixNtoNeutrinoNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun channelCreate(flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoChannelCreate(flags.toInt()) as Int).toCInt()

public actual fun channelCreateR(flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoChannelCreateR(flags.toInt()) as Int).toCInt()

public actual fun channelCreatePulsePool(flags: CUint, config: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoChannelCreatePulsePool(flags.toInt(), config.rawAddress.toString()) as Int).toCInt()

public actual fun channelCreateExt(flags: CUint, mode: ModeT, bufsize: Usize, maxnumbuf: CUint, ev: ConstPtr, cred: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoChannelCreateExt(flags.toInt(), mode.toInt(), bufsize.toLong().toString(), maxnumbuf.toInt(), ev.rawAddress.toString(), cred.rawAddress.toString()) as Int).toCInt()

public actual fun channelDestroy(chid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoChannelDestroy(chid.toInt()) as Int).toCInt()

public actual fun channelDestroyR(chid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoChannelDestroyR(chid.toInt()) as Int).toCInt()

public actual fun connectAttach(nd: UInt, pid: PidT, chid: CInt, index: CUint, flags: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectAttach(nd.toInt(), pid, chid.toInt(), index.toInt(), flags.toInt()) as Int).toCInt()

public actual fun connectAttachR(nd: UInt, pid: PidT, chid: CInt, index: CUint, flags: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectAttachR(nd.toInt(), pid, chid.toInt(), index.toInt(), flags.toInt()) as Int).toCInt()

public actual fun connectDetach(coid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectDetach(coid.toInt()) as Int).toCInt()

public actual fun connectDetachR(coid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectDetachR(coid.toInt()) as Int).toCInt()

public actual fun connectServerInfo(pid: PidT, coid: CInt, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectServerInfo(pid, coid.toInt(), info.rawAddress.toString()) as Int).toCInt()

public actual fun connectServerInfoR(pid: PidT, coid: CInt, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectServerInfoR(pid, coid.toInt(), info.rawAddress.toString()) as Int).toCInt()

public actual fun connectClientInfoExtraArgs(scoid: CInt, infoPp: MutPtr, ngroups: CInt, abilities: MutPtr, nable: CInt, typeId: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectClientInfoExtraArgs(scoid.toInt(), infoPp.rawAddress.toString(), ngroups.toInt(), abilities.rawAddress.toString(), nable.toInt(), typeId.rawAddress.toString()) as Int).toCInt()

public actual fun connectClientInfoExtraArgsR(scoid: CInt, infoPp: MutPtr, ngroups: CInt, abilities: MutPtr, nable: CInt, typeId: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectClientInfoExtraArgsR(scoid.toInt(), infoPp.rawAddress.toString(), ngroups.toInt(), abilities.rawAddress.toString(), nable.toInt(), typeId.rawAddress.toString()) as Int).toCInt()

public actual fun connectClientInfo(scoid: CInt, info: MutPtr, ngroups: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectClientInfo(scoid.toInt(), info.rawAddress.toString(), ngroups.toInt()) as Int).toCInt()

public actual fun connectClientInfoR(scoid: CInt, info: MutPtr, ngroups: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectClientInfoR(scoid.toInt(), info.rawAddress.toString(), ngroups.toInt()) as Int).toCInt()

public actual fun connectClientInfoExt(scoid: CInt, infoPp: MutPtr, flags: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectClientInfoExt(scoid.toInt(), infoPp.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun clientInfoExtFree(infoPp: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoClientInfoExtFree(infoPp.rawAddress.toString()) as Int).toCInt()

public actual fun connectClientInfoAble(scoid: CInt, infoPp: MutPtr, flags: CInt, abilities: MutPtr, nable: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectClientInfoAble(scoid.toInt(), infoPp.rawAddress.toString(), flags.toInt(), abilities.rawAddress.toString(), nable.toInt()) as Int).toCInt()

public actual fun connectFlags(pid: PidT, coid: CInt, mask: CUint, bits: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectFlags(pid, coid.toInt(), mask.toInt(), bits.toInt()) as Int).toCInt()

public actual fun connectFlagsR(pid: PidT, coid: CInt, mask: CUint, bits: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectFlagsR(pid, coid.toInt(), mask.toInt(), bits.toInt()) as Int).toCInt()

public actual fun channelConnectAttr(id: CUint, oldAttr: MutPtr, newAttr: MutPtr, flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoChannelConnectAttr(id.toInt(), oldAttr.rawAddress.toString(), newAttr.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun msgSend(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSend(coid.toInt(), smsg.rawAddress.toString(), sbytes.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()) as String).toLong().toCLong()

public actual fun msgSendR(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendR(coid.toInt(), smsg.rawAddress.toString(), sbytes.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()) as String).toLong().toCLong()

public actual fun msgSendnc(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendnc(coid.toInt(), smsg.rawAddress.toString(), sbytes.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()) as String).toLong().toCLong()

public actual fun msgSendncR(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendncR(coid.toInt(), smsg.rawAddress.toString(), sbytes.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()) as String).toLong().toCLong()

public actual fun msgSendsv(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendsv(coid.toInt(), smsg.rawAddress.toString(), sbytes.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()) as String).toLong().toCLong()

public actual fun msgSendsvR(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendsvR(coid.toInt(), smsg.rawAddress.toString(), sbytes.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()) as String).toLong().toCLong()

public actual fun msgSendsvnc(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendsvnc(coid.toInt(), smsg.rawAddress.toString(), sbytes.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()) as String).toLong().toCLong()

public actual fun msgSendsvncR(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendsvncR(coid.toInt(), smsg.rawAddress.toString(), sbytes.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()) as String).toLong().toCLong()

public actual fun msgSendvs(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendvs(coid.toInt(), siov.rawAddress.toString(), sparts.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()) as String).toLong().toCLong()

public actual fun msgSendvsR(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendvsR(coid.toInt(), siov.rawAddress.toString(), sparts.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()) as String).toLong().toCLong()

public actual fun msgSendvsnc(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendvsnc(coid.toInt(), siov.rawAddress.toString(), sparts.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()) as String).toLong().toCLong()

public actual fun msgSendvsncR(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendvsncR(coid.toInt(), siov.rawAddress.toString(), sparts.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()) as String).toLong().toCLong()

public actual fun msgSendv(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendv(coid.toInt(), siov.rawAddress.toString(), sparts.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()) as String).toLong().toCLong()

public actual fun msgSendvR(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendvR(coid.toInt(), siov.rawAddress.toString(), sparts.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()) as String).toLong().toCLong()

public actual fun msgSendvnc(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendvnc(coid.toInt(), siov.rawAddress.toString(), sparts.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()) as String).toLong().toCLong()

public actual fun msgSendvncR(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendvncR(coid.toInt(), siov.rawAddress.toString(), sparts.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()) as String).toLong().toCLong()

public actual fun msgReceive(chid: CInt, msg: MutPtr, bytes: Usize, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReceive(chid.toInt(), msg.rawAddress.toString(), bytes.toLong().toString(), info.rawAddress.toString()) as Int).toCInt()

public actual fun msgReceiveR(chid: CInt, msg: MutPtr, bytes: Usize, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReceiveR(chid.toInt(), msg.rawAddress.toString(), bytes.toLong().toString(), info.rawAddress.toString()) as Int).toCInt()

public actual fun msgReceivev(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReceivev(chid.toInt(), iov.rawAddress.toString(), parts.toLong().toString(), info.rawAddress.toString()) as Int).toCInt()

public actual fun msgReceivevR(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReceivevR(chid.toInt(), iov.rawAddress.toString(), parts.toLong().toString(), info.rawAddress.toString()) as Int).toCInt()

public actual fun msgReceivePulse(chid: CInt, pulse: MutPtr, bytes: Usize, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReceivePulse(chid.toInt(), pulse.rawAddress.toString(), bytes.toLong().toString(), info.rawAddress.toString()) as Int).toCInt()

public actual fun msgReceivePulseR(chid: CInt, pulse: MutPtr, bytes: Usize, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReceivePulseR(chid.toInt(), pulse.rawAddress.toString(), bytes.toLong().toString(), info.rawAddress.toString()) as Int).toCInt()

public actual fun msgReceivePulsev(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReceivePulsev(chid.toInt(), iov.rawAddress.toString(), parts.toLong().toString(), info.rawAddress.toString()) as Int).toCInt()

public actual fun msgReceivePulsevR(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReceivePulsevR(chid.toInt(), iov.rawAddress.toString(), parts.toLong().toString(), info.rawAddress.toString()) as Int).toCInt()

public actual fun msgReply(rcvid: CInt, status: CLong, msg: ConstPtr, bytes: Usize): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReply(rcvid.toInt(), status.toLong().toString(), msg.rawAddress.toString(), bytes.toLong().toString()) as Int).toCInt()

public actual fun msgReplyR(rcvid: CInt, status: CLong, msg: ConstPtr, bytes: Usize): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReplyR(rcvid.toInt(), status.toLong().toString(), msg.rawAddress.toString(), bytes.toLong().toString()) as Int).toCInt()

public actual fun msgReplyv(rcvid: CInt, status: CLong, iov: ConstPtr, parts: Usize): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReplyv(rcvid.toInt(), status.toLong().toString(), iov.rawAddress.toString(), parts.toLong().toString()) as Int).toCInt()

public actual fun msgReplyvR(rcvid: CInt, status: CLong, iov: ConstPtr, parts: Usize): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReplyvR(rcvid.toInt(), status.toLong().toString(), iov.rawAddress.toString(), parts.toLong().toString()) as Int).toCInt()

public actual fun msgReadiov(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize, flags: CInt): Isize =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReadiov(rcvid.toInt(), iov.rawAddress.toString(), parts.toLong().toString(), offset.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun msgReadiovR(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize, flags: CInt): Isize =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReadiovR(rcvid.toInt(), iov.rawAddress.toString(), parts.toLong().toString(), offset.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun msgRead(rcvid: CInt, msg: MutPtr, bytes: Usize, offset: Usize): Isize =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgRead(rcvid.toInt(), msg.rawAddress.toString(), bytes.toLong().toString(), offset.toLong().toString()) as String).toLong().toIsize()

public actual fun msgReadR(rcvid: CInt, msg: MutPtr, bytes: Usize, offset: Usize): Isize =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReadR(rcvid.toInt(), msg.rawAddress.toString(), bytes.toLong().toString(), offset.toLong().toString()) as String).toLong().toIsize()

public actual fun msgReadv(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReadv(rcvid.toInt(), iov.rawAddress.toString(), parts.toLong().toString(), offset.toLong().toString()) as String).toLong().toIsize()

public actual fun msgReadvR(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReadvR(rcvid.toInt(), iov.rawAddress.toString(), parts.toLong().toString(), offset.toLong().toString()) as String).toLong().toIsize()

public actual fun msgWrite(rcvid: CInt, msg: ConstPtr, bytes: Usize, offset: Usize): Isize =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgWrite(rcvid.toInt(), msg.rawAddress.toString(), bytes.toLong().toString(), offset.toLong().toString()) as String).toLong().toIsize()

public actual fun msgWriteR(rcvid: CInt, msg: ConstPtr, bytes: Usize, offset: Usize): Isize =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgWriteR(rcvid.toInt(), msg.rawAddress.toString(), bytes.toLong().toString(), offset.toLong().toString()) as String).toLong().toIsize()

public actual fun msgWritev(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgWritev(rcvid.toInt(), iov.rawAddress.toString(), parts.toLong().toString(), offset.toLong().toString()) as String).toLong().toIsize()

public actual fun msgWritevR(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgWritevR(rcvid.toInt(), iov.rawAddress.toString(), parts.toLong().toString(), offset.toLong().toString()) as String).toLong().toIsize()

public actual fun msgSendPulse(coid: CInt, priority: CInt, code: CInt, value: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendPulse(coid.toInt(), priority.toInt(), code.toInt(), value.toInt()) as Int).toCInt()

public actual fun msgSendPulseR(coid: CInt, priority: CInt, code: CInt, value: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendPulseR(coid.toInt(), priority.toInt(), code.toInt(), value.toInt()) as Int).toCInt()

public actual fun msgSendPulsePtr(coid: CInt, priority: CInt, code: CInt, value: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendPulsePtr(coid.toInt(), priority.toInt(), code.toInt(), value.rawAddress.toString()) as Int).toCInt()

public actual fun msgSendPulsePtrR(coid: CInt, priority: CInt, code: CInt, value: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendPulsePtrR(coid.toInt(), priority.toInt(), code.toInt(), value.rawAddress.toString()) as Int).toCInt()

public actual fun msgDeliverEvent(rcvid: CInt, event: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgDeliverEvent(rcvid.toInt(), event.rawAddress.toString()) as Int).toCInt()

public actual fun msgDeliverEventR(rcvid: CInt, event: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgDeliverEventR(rcvid.toInt(), event.rawAddress.toString()) as Int).toCInt()

public actual fun msgVerifyEvent(rcvid: CInt, event: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgVerifyEvent(rcvid.toInt(), event.rawAddress.toString()) as Int).toCInt()

public actual fun msgVerifyEventR(rcvid: CInt, event: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgVerifyEventR(rcvid.toInt(), event.rawAddress.toString()) as Int).toCInt()

public actual fun msgRegisterEvent(event: MutPtr, coid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgRegisterEvent(event.rawAddress.toString(), coid.toInt()) as Int).toCInt()

public actual fun msgRegisterEventR(event: MutPtr, coid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgRegisterEventR(event.rawAddress.toString(), coid.toInt()) as Int).toCInt()

public actual fun msgUnregisterEvent(event: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgUnregisterEvent(event.rawAddress.toString()) as Int).toCInt()

public actual fun msgUnregisterEventR(event: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgUnregisterEventR(event.rawAddress.toString()) as Int).toCInt()

public actual fun msgInfo(rcvid: CInt, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgInfo(rcvid.toInt(), info.rawAddress.toString()) as Int).toCInt()

public actual fun msgInfoR(rcvid: CInt, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgInfoR(rcvid.toInt(), info.rawAddress.toString()) as Int).toCInt()

public actual fun msgKeyData(rcvid: CInt, oper: CInt, key: UInt, newkey: MutPtr, iov: ConstPtr, parts: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgKeyData(rcvid.toInt(), oper.toInt(), key.toInt(), newkey.rawAddress.toString(), iov.rawAddress.toString(), parts.toInt()) as Int).toCInt()

public actual fun msgKeyDataR(rcvid: CInt, oper: CInt, key: UInt, newkey: MutPtr, iov: ConstPtr, parts: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgKeyDataR(rcvid.toInt(), oper.toInt(), key.toInt(), newkey.rawAddress.toString(), iov.rawAddress.toString(), parts.toInt()) as Int).toCInt()

public actual fun msgError(rcvid: CInt, err: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgError(rcvid.toInt(), err.toInt()) as Int).toCInt()

public actual fun msgErrorR(rcvid: CInt, err: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgErrorR(rcvid.toInt(), err.toInt()) as Int).toCInt()

public actual fun msgCurrent(rcvid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgCurrent(rcvid.toInt()) as Int).toCInt()

public actual fun msgCurrentR(rcvid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgCurrentR(rcvid.toInt()) as Int).toCInt()

public actual fun msgSendAsyncGbl(coid: CInt, smsg: ConstPtr, sbytes: Usize, msgPrio: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendAsyncGbl(coid.toInt(), smsg.rawAddress.toString(), sbytes.toLong().toString(), msgPrio.toInt()) as Int).toCInt()

public actual fun msgSendAsync(coid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendAsync(coid.toInt()) as Int).toCInt()

public actual fun msgReceiveAsyncGbl(chid: CInt, rmsg: MutPtr, rbytes: Usize, info: MutPtr, coid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReceiveAsyncGbl(chid.toInt(), rmsg.rawAddress.toString(), rbytes.toLong().toString(), info.rawAddress.toString(), coid.toInt()) as Int).toCInt()

public actual fun msgReceiveAsync(chid: CInt, iov: ConstPtr, parts: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReceiveAsync(chid.toInt(), iov.rawAddress.toString(), parts.toInt()) as Int).toCInt()

public actual fun msgPause(rcvid: CInt, cookie: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgPause(rcvid.toInt(), cookie.toInt()) as Int).toCInt()

public actual fun msgPauseR(rcvid: CInt, cookie: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgPauseR(rcvid.toInt(), cookie.toInt()) as Int).toCInt()

public actual fun signalKill(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalKill(nd.toInt(), pid, tid.toInt(), signo.toInt(), code.toInt(), value.toInt()) as Int).toCInt()

public actual fun signalKillR(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalKillR(nd.toInt(), pid, tid.toInt(), signo.toInt(), code.toInt(), value.toInt()) as Int).toCInt()

public actual fun signalKillSigval(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalKillSigval(nd.toInt(), pid, tid.toInt(), signo.toInt(), code.toInt(), value.rawAddress.toString()) as Int).toCInt()

public actual fun signalKillSigvalR(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalKillSigvalR(nd.toInt(), pid, tid.toInt(), signo.toInt(), code.toInt(), value.rawAddress.toString()) as Int).toCInt()

public actual fun signalReturn(info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalReturn(info.rawAddress.toString()) as Int).toCInt()

public actual fun signalFault(sigcode: CUint, regs: MutPtr, refaddr: Usize): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalFault(sigcode.toInt(), regs.rawAddress.toString(), refaddr.toLong().toString()) as Int).toCInt()

public actual fun signalAction(pid: PidT, sigstub: CFnPtr, signo: CInt, act: ConstPtr, oact: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalAction(pid, sigstub.rawAddress.toString(), signo.toInt(), act.rawAddress.toString(), oact.rawAddress.toString()) as Int).toCInt()

public actual fun signalActionR(pid: PidT, sigstub: CFnPtr, signo: CInt, act: ConstPtr, oact: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalActionR(pid, sigstub.rawAddress.toString(), signo.toInt(), act.rawAddress.toString(), oact.rawAddress.toString()) as Int).toCInt()

public actual fun signalProcmask(pid: PidT, tid: CInt, how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalProcmask(pid, tid.toInt(), how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()) as Int).toCInt()

public actual fun signalProcmaskR(pid: PidT, tid: CInt, how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalProcmaskR(pid, tid.toInt(), how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()) as Int).toCInt()

public actual fun signalSuspend(set: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalSuspend(set.rawAddress.toString()) as Int).toCInt()

public actual fun signalSuspendR(set: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalSuspendR(set.rawAddress.toString()) as Int).toCInt()

public actual fun signalWaitinfo(set: ConstPtr, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalWaitinfo(set.rawAddress.toString(), info.rawAddress.toString()) as Int).toCInt()

public actual fun signalWaitinfoR(set: ConstPtr, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalWaitinfoR(set.rawAddress.toString(), info.rawAddress.toString()) as Int).toCInt()

public actual fun signalWaitinfoMask(set: ConstPtr, info: MutPtr, mask: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalWaitinfoMask(set.rawAddress.toString(), info.rawAddress.toString(), mask.rawAddress.toString()) as Int).toCInt()

public actual fun signalWaitinfoMaskR(set: ConstPtr, info: MutPtr, mask: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalWaitinfoMaskR(set.rawAddress.toString(), info.rawAddress.toString(), mask.rawAddress.toString()) as Int).toCInt()

public actual fun threadCreate(pid: PidT, func: CFnPtr, arg: MutPtr, attr: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadCreate(pid, func.rawAddress.toString(), arg.rawAddress.toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun threadCreateR(pid: PidT, func: CFnPtr, arg: MutPtr, attr: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadCreateR(pid, func.rawAddress.toString(), arg.rawAddress.toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun threadDestroy(tid: CInt, priority: CInt, status: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadDestroy(tid.toInt(), priority.toInt(), status.rawAddress.toString()) as Int).toCInt()

public actual fun threadDestroyR(tid: CInt, priority: CInt, status: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadDestroyR(tid.toInt(), priority.toInt(), status.rawAddress.toString()) as Int).toCInt()

public actual fun threadDetach(tid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadDetach(tid.toInt()) as Int).toCInt()

public actual fun threadDetachR(tid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadDetachR(tid.toInt()) as Int).toCInt()

public actual fun threadJoin(tid: CInt, status: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadJoin(tid.toInt(), status.rawAddress.toString()) as Int).toCInt()

public actual fun threadJoinR(tid: CInt, status: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadJoinR(tid.toInt(), status.rawAddress.toString()) as Int).toCInt()

public actual fun threadCancel(tid: CInt, canstub: CFnPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadCancel(tid.toInt(), canstub.rawAddress.toString()) as Int).toCInt()

public actual fun threadCancelR(tid: CInt, canstub: CFnPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadCancelR(tid.toInt(), canstub.rawAddress.toString()) as Int).toCInt()

public actual fun threadCtl(cmd: CInt, data: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadCtl(cmd.toInt(), data.rawAddress.toString()) as Int).toCInt()

public actual fun threadCtlR(cmd: CInt, data: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadCtlR(cmd.toInt(), data.rawAddress.toString()) as Int).toCInt()

public actual fun threadCtlExt(pid: PidT, tid: CInt, cmd: CInt, data: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadCtlExt(pid, tid.toInt(), cmd.toInt(), data.rawAddress.toString()) as Int).toCInt()

public actual fun threadCtlExtR(pid: PidT, tid: CInt, cmd: CInt, data: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadCtlExtR(pid, tid.toInt(), cmd.toInt(), data.rawAddress.toString()) as Int).toCInt()

public actual fun interruptHookTrace(handler: CFnPtr?, flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptHookTrace((handler?.rawAddress ?: 0L).toString(), flags.toInt()) as Int).toCInt()

public actual fun interruptHookIdle(handler: CFnPtr?, flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptHookIdle((handler?.rawAddress ?: 0L).toString(), flags.toInt()) as Int).toCInt()

public actual fun interruptHookIdle2(handler: CFnPtr?, flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptHookIdle2((handler?.rawAddress ?: 0L).toString(), flags.toInt()) as Int).toCInt()

public actual fun interruptHookOverdriveEvent(event: ConstPtr, flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptHookOverdriveEvent(event.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun interruptAttachEvent(intr: CInt, event: ConstPtr, flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptAttachEvent(intr.toInt(), event.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun interruptAttachEventR(intr: CInt, event: ConstPtr, flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptAttachEventR(intr.toInt(), event.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun interruptAttach(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptAttach(intr.toInt(), (handler?.rawAddress ?: 0L).toString(), area.rawAddress.toString(), size.toInt(), flags.toInt()) as Int).toCInt()

public actual fun interruptAttachR(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptAttachR(intr.toInt(), (handler?.rawAddress ?: 0L).toString(), area.rawAddress.toString(), size.toInt(), flags.toInt()) as Int).toCInt()

public actual fun interruptAttachArray(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptAttachArray(intr.toInt(), (handler?.rawAddress ?: 0L).toString(), area.rawAddress.toString(), size.toInt(), flags.toInt()) as Int).toCInt()

public actual fun interruptAttachArrayR(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptAttachArrayR(intr.toInt(), (handler?.rawAddress ?: 0L).toString(), area.rawAddress.toString(), size.toInt(), flags.toInt()) as Int).toCInt()

public actual fun interruptDetach(id: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptDetach(id.toInt()) as Int).toCInt()

public actual fun interruptDetachR(id: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptDetachR(id.toInt()) as Int).toCInt()

public actual fun interruptWait(flags: CInt, timeout: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptWait(flags.toInt(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun interruptWaitR(flags: CInt, timeout: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptWaitR(flags.toInt(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun interruptCharacteristic(type: CInt, id: CInt, new: MutPtr, old: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptCharacteristic(type.toInt(), id.toInt(), new.rawAddress.toString(), old.rawAddress.toString()) as Int).toCInt()

public actual fun interruptCharacteristicR(type: CInt, id: CInt, new: MutPtr, old: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptCharacteristicR(type.toInt(), id.toInt(), new.rawAddress.toString(), old.rawAddress.toString()) as Int).toCInt()

public actual fun schedGet(pid: PidT, tid: CInt, param: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedGet(pid, tid.toInt(), param.rawAddress.toString()) as Int).toCInt()

public actual fun schedGetR(pid: PidT, tid: CInt, param: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedGetR(pid, tid.toInt(), param.rawAddress.toString()) as Int).toCInt()

public actual fun schedGetCpuNum(): CUint =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedGetCpuNum() as Int).toCUint()

public actual fun schedSet(pid: PidT, tid: CInt, algorithm: CInt, param: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedSet(pid, tid.toInt(), algorithm.toInt(), param.rawAddress.toString()) as Int).toCInt()

public actual fun schedSetR(pid: PidT, tid: CInt, algorithm: CInt, param: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedSetR(pid, tid.toInt(), algorithm.toInt(), param.rawAddress.toString()) as Int).toCInt()

public actual fun schedInfo(pid: PidT, algorithm: CInt, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedInfo(pid, algorithm.toInt(), info.rawAddress.toString()) as Int).toCInt()

public actual fun schedInfoR(pid: PidT, algorithm: CInt, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedInfoR(pid, algorithm.toInt(), info.rawAddress.toString()) as Int).toCInt()

public actual fun schedYield(): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedYield() as Int).toCInt()

public actual fun schedYieldR(): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedYieldR() as Int).toCInt()

public actual fun schedCtl(cmd: CInt, data: MutPtr, length: Usize): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedCtl(cmd.toInt(), data.rawAddress.toString(), length.toLong().toString()) as Int).toCInt()

public actual fun schedCtlR(cmd: CInt, data: MutPtr, length: Usize): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedCtlR(cmd.toInt(), data.rawAddress.toString(), length.toLong().toString()) as Int).toCInt()

public actual fun schedJobCreate(job: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedJobCreate(job.rawAddress.toString()) as Int).toCInt()

public actual fun schedJobCreateR(job: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedJobCreateR(job.rawAddress.toString()) as Int).toCInt()

public actual fun schedJobDestroy(job: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedJobDestroy(job.rawAddress.toString()) as Int).toCInt()

public actual fun schedJobDestroyR(job: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedJobDestroyR(job.rawAddress.toString()) as Int).toCInt()

public actual fun schedWaypoint(job: MutPtr, new: ConstPtr, max: ConstPtr, old: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedWaypoint(job.rawAddress.toString(), new.rawAddress.toString(), max.rawAddress.toString(), old.rawAddress.toString()) as Int).toCInt()

public actual fun schedWaypointR(job: MutPtr, new: ConstPtr, max: ConstPtr, old: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedWaypointR(job.rawAddress.toString(), new.rawAddress.toString(), max.rawAddress.toString(), old.rawAddress.toString()) as Int).toCInt()

public actual fun timerCreate(id: ClockidT, notify: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerCreate(id.toInt(), notify.rawAddress.toString()) as Int).toCInt()

public actual fun timerCreateR(id: ClockidT, notify: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerCreateR(id.toInt(), notify.rawAddress.toString()) as Int).toCInt()

public actual fun timerDestroy(id: TimerT): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerDestroy(id.toInt()) as Int).toCInt()

public actual fun timerDestroyR(id: TimerT): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerDestroyR(id.toInt()) as Int).toCInt()

public actual fun timerSettime(id: TimerT, flags: CInt, itime: ConstPtr, oitime: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerSettime(id.toInt(), flags.toInt(), itime.rawAddress.toString(), oitime.rawAddress.toString()) as Int).toCInt()

public actual fun timerSettimeR(id: TimerT, flags: CInt, itime: ConstPtr, oitime: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerSettimeR(id.toInt(), flags.toInt(), itime.rawAddress.toString(), oitime.rawAddress.toString()) as Int).toCInt()

public actual fun timerInfo(pid: PidT, id: TimerT, flags: CInt, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerInfo(pid, id.toInt(), flags.toInt(), info.rawAddress.toString()) as Int).toCInt()

public actual fun timerInfoR(pid: PidT, id: TimerT, flags: CInt, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerInfoR(pid, id.toInt(), flags.toInt(), info.rawAddress.toString()) as Int).toCInt()

public actual fun timerAlarm(id: ClockidT, itime: ConstPtr, otime: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerAlarm(id.toInt(), itime.rawAddress.toString(), otime.rawAddress.toString()) as Int).toCInt()

public actual fun timerAlarmR(id: ClockidT, itime: ConstPtr, otime: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerAlarmR(id.toInt(), itime.rawAddress.toString(), otime.rawAddress.toString()) as Int).toCInt()

public actual fun timerTimeout(id: ClockidT, flags: CInt, notify: ConstPtr, ntime: ConstPtr, otime: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerTimeout(id.toInt(), flags.toInt(), notify.rawAddress.toString(), ntime.rawAddress.toString(), otime.rawAddress.toString()) as Int).toCInt()

public actual fun timerTimeoutR(id: ClockidT, flags: CInt, notify: ConstPtr, ntime: ConstPtr, otime: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerTimeoutR(id.toInt(), flags.toInt(), notify.rawAddress.toString(), ntime.rawAddress.toString(), otime.rawAddress.toString()) as Int).toCInt()

public actual fun syncTypeCreate(type: CUint, sync: MutPtr, attr: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncTypeCreate(type.toInt(), sync.rawAddress.toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun syncTypeCreateR(type: CUint, sync: MutPtr, attr: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncTypeCreateR(type.toInt(), sync.rawAddress.toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun syncDestroy(sync: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncDestroy(sync.rawAddress.toString()) as Int).toCInt()

public actual fun syncDestroyR(sync: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncDestroyR(sync.rawAddress.toString()) as Int).toCInt()

public actual fun syncCtl(cmd: CInt, sync: MutPtr, data: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncCtl(cmd.toInt(), sync.rawAddress.toString(), data.rawAddress.toString()) as Int).toCInt()

public actual fun syncCtlR(cmd: CInt, sync: MutPtr, data: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncCtlR(cmd.toInt(), sync.rawAddress.toString(), data.rawAddress.toString()) as Int).toCInt()

public actual fun syncMutexEvent(sync: MutPtr, event: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncMutexEvent(sync.rawAddress.toString(), event.rawAddress.toString()) as Int).toCInt()

public actual fun syncMutexEventR(sync: MutPtr, event: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncMutexEventR(sync.rawAddress.toString(), event.rawAddress.toString()) as Int).toCInt()

public actual fun syncMutexLock(sync: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncMutexLock(sync.rawAddress.toString()) as Int).toCInt()

public actual fun syncMutexLockR(sync: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncMutexLockR(sync.rawAddress.toString()) as Int).toCInt()

public actual fun syncMutexUnlock(sync: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncMutexUnlock(sync.rawAddress.toString()) as Int).toCInt()

public actual fun syncMutexUnlockR(sync: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncMutexUnlockR(sync.rawAddress.toString()) as Int).toCInt()

public actual fun syncMutexRevive(sync: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncMutexRevive(sync.rawAddress.toString()) as Int).toCInt()

public actual fun syncMutexReviveR(sync: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncMutexReviveR(sync.rawAddress.toString()) as Int).toCInt()

public actual fun syncCondvarWait(sync: MutPtr, mutex: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncCondvarWait(sync.rawAddress.toString(), mutex.rawAddress.toString()) as Int).toCInt()

public actual fun syncCondvarWaitR(sync: MutPtr, mutex: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncCondvarWaitR(sync.rawAddress.toString(), mutex.rawAddress.toString()) as Int).toCInt()

public actual fun syncCondvarSignal(sync: MutPtr, all: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncCondvarSignal(sync.rawAddress.toString(), all.toInt()) as Int).toCInt()

public actual fun syncCondvarSignalR(sync: MutPtr, all: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncCondvarSignalR(sync.rawAddress.toString(), all.toInt()) as Int).toCInt()

public actual fun syncSemPost(sync: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncSemPost(sync.rawAddress.toString()) as Int).toCInt()

public actual fun syncSemPostR(sync: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncSemPostR(sync.rawAddress.toString()) as Int).toCInt()

public actual fun syncSemWait(sync: MutPtr, tryto: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncSemWait(sync.rawAddress.toString(), tryto.toInt()) as Int).toCInt()

public actual fun syncSemWaitR(sync: MutPtr, tryto: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncSemWaitR(sync.rawAddress.toString(), tryto.toInt()) as Int).toCInt()

public actual fun clockTime(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoClockTime(id.toInt(), new.rawAddress.toString(), old.rawAddress.toString()) as Int).toCInt()

public actual fun clockTimeR(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoClockTimeR(id.toInt(), new.rawAddress.toString(), old.rawAddress.toString()) as Int).toCInt()

public actual fun clockAdjust(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoClockAdjust(id.toInt(), new.rawAddress.toString(), old.rawAddress.toString()) as Int).toCInt()

public actual fun clockAdjustR(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoClockAdjustR(id.toInt(), new.rawAddress.toString(), old.rawAddress.toString()) as Int).toCInt()

public actual fun clockPeriod(id: ClockidT, new: ConstPtr, old: MutPtr, reserved: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoClockPeriod(id.toInt(), new.rawAddress.toString(), old.rawAddress.toString(), reserved.toInt()) as Int).toCInt()

public actual fun clockPeriodR(id: ClockidT, new: ConstPtr, old: MutPtr, reserved: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoClockPeriodR(id.toInt(), new.rawAddress.toString(), old.rawAddress.toString(), reserved.toInt()) as Int).toCInt()

public actual fun clockId(pid: PidT, tid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoClockId(pid, tid.toInt()) as Int).toCInt()

public actual fun clockIdR(pid: PidT, tid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoClockIdR(pid, tid.toInt()) as Int).toCInt()

public actual fun interruptMask(intr: CInt, id: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptMask(intr.toInt(), id.toInt()) as Int).toCInt()

public actual fun interruptUnmask(intr: CInt, id: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptUnmask(intr.toInt(), id.toInt()) as Int).toCInt()
