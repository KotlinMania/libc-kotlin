@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.nto

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private val unixNtoNeutrinoNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun channelCreate(flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoChannelCreate(flags.toInt()) as Int)

public actual fun channelCreateR(flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoChannelCreateR(flags.toInt()) as Int)

public actual fun channelCreatePulsePool(flags: CUint, config: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoChannelCreatePulsePool(flags.toInt(), config.rawAddress.toString()) as Int)

public actual fun channelCreateExt(flags: CUint, mode: ModeT, bufsize: ULong, maxnumbuf: CUint, ev: ConstPtr, cred: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoChannelCreateExt(flags.toInt(), mode.toInt(), bufsize.toLong().toString(), maxnumbuf.toInt(), ev.rawAddress.toString(), cred.rawAddress.toString()) as Int)

public actual fun channelDestroy(chid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoChannelDestroy(chid) as Int)

public actual fun channelDestroyR(chid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoChannelDestroyR(chid) as Int)

public actual fun connectAttach(nd: UInt, pid: PidT, chid: CInt, index: CUint, flags: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectAttach(nd.toInt(), pid, chid, index.toInt(), flags) as Int)

public actual fun connectAttachR(nd: UInt, pid: PidT, chid: CInt, index: CUint, flags: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectAttachR(nd.toInt(), pid, chid, index.toInt(), flags) as Int)

public actual fun connectDetach(coid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectDetach(coid) as Int)

public actual fun connectDetachR(coid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectDetachR(coid) as Int)

public actual fun connectServerInfo(pid: PidT, coid: CInt, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectServerInfo(pid, coid, info.rawAddress.toString()) as Int)

public actual fun connectServerInfoR(pid: PidT, coid: CInt, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectServerInfoR(pid, coid, info.rawAddress.toString()) as Int)

public actual fun connectClientInfoExtraArgs(scoid: CInt, infoPp: MutPtr, ngroups: CInt, abilities: MutPtr, nable: CInt, typeId: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectClientInfoExtraArgs(scoid, infoPp.rawAddress.toString(), ngroups, abilities.rawAddress.toString(), nable, typeId.rawAddress.toString()) as Int)

public actual fun connectClientInfoExtraArgsR(scoid: CInt, infoPp: MutPtr, ngroups: CInt, abilities: MutPtr, nable: CInt, typeId: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectClientInfoExtraArgsR(scoid, infoPp.rawAddress.toString(), ngroups, abilities.rawAddress.toString(), nable, typeId.rawAddress.toString()) as Int)

public actual fun connectClientInfo(scoid: CInt, info: MutPtr, ngroups: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectClientInfo(scoid, info.rawAddress.toString(), ngroups) as Int)

public actual fun connectClientInfoR(scoid: CInt, info: MutPtr, ngroups: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectClientInfoR(scoid, info.rawAddress.toString(), ngroups) as Int)

public actual fun connectClientInfoExt(scoid: CInt, infoPp: MutPtr, flags: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectClientInfoExt(scoid, infoPp.rawAddress.toString(), flags) as Int)

public actual fun clientInfoExtFree(infoPp: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoClientInfoExtFree(infoPp.rawAddress.toString()) as Int)

public actual fun connectClientInfoAble(scoid: CInt, infoPp: MutPtr, flags: CInt, abilities: MutPtr, nable: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectClientInfoAble(scoid, infoPp.rawAddress.toString(), flags, abilities.rawAddress.toString(), nable) as Int)

public actual fun connectFlags(pid: PidT, coid: CInt, mask: CUint, bits: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectFlags(pid, coid, mask.toInt(), bits.toInt()) as Int)

public actual fun connectFlagsR(pid: PidT, coid: CInt, mask: CUint, bits: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoConnectFlagsR(pid, coid, mask.toInt(), bits.toInt()) as Int)

public actual fun channelConnectAttr(id: CUint, oldAttr: MutPtr, newAttr: MutPtr, flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoChannelConnectAttr(id.toInt(), oldAttr.rawAddress.toString(), newAttr.rawAddress.toString(), flags.toInt()) as Int)

public actual fun msgSend(coid: CInt, smsg: ConstPtr, sbytes: ULong, rmsg: MutPtr, rbytes: ULong): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSend(coid, smsg.rawAddress.toString(), sbytes.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()) as String).toLong()

public actual fun msgSendR(coid: CInt, smsg: ConstPtr, sbytes: ULong, rmsg: MutPtr, rbytes: ULong): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendR(coid, smsg.rawAddress.toString(), sbytes.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()) as String).toLong()

public actual fun msgSendnc(coid: CInt, smsg: ConstPtr, sbytes: ULong, rmsg: MutPtr, rbytes: ULong): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendnc(coid, smsg.rawAddress.toString(), sbytes.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()) as String).toLong()

public actual fun msgSendncR(coid: CInt, smsg: ConstPtr, sbytes: ULong, rmsg: MutPtr, rbytes: ULong): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendncR(coid, smsg.rawAddress.toString(), sbytes.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()) as String).toLong()

public actual fun msgSendsv(coid: CInt, smsg: ConstPtr, sbytes: ULong, riov: ConstPtr, rparts: ULong): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendsv(coid, smsg.rawAddress.toString(), sbytes.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()) as String).toLong()

public actual fun msgSendsvR(coid: CInt, smsg: ConstPtr, sbytes: ULong, riov: ConstPtr, rparts: ULong): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendsvR(coid, smsg.rawAddress.toString(), sbytes.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()) as String).toLong()

public actual fun msgSendsvnc(coid: CInt, smsg: ConstPtr, sbytes: ULong, riov: ConstPtr, rparts: ULong): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendsvnc(coid, smsg.rawAddress.toString(), sbytes.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()) as String).toLong()

public actual fun msgSendsvncR(coid: CInt, smsg: ConstPtr, sbytes: ULong, riov: ConstPtr, rparts: ULong): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendsvncR(coid, smsg.rawAddress.toString(), sbytes.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()) as String).toLong()

public actual fun msgSendvs(coid: CInt, siov: ConstPtr, sparts: ULong, rmsg: MutPtr, rbytes: ULong): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendvs(coid, siov.rawAddress.toString(), sparts.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()) as String).toLong()

public actual fun msgSendvsR(coid: CInt, siov: ConstPtr, sparts: ULong, rmsg: MutPtr, rbytes: ULong): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendvsR(coid, siov.rawAddress.toString(), sparts.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()) as String).toLong()

public actual fun msgSendvsnc(coid: CInt, siov: ConstPtr, sparts: ULong, rmsg: MutPtr, rbytes: ULong): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendvsnc(coid, siov.rawAddress.toString(), sparts.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()) as String).toLong()

public actual fun msgSendvsncR(coid: CInt, siov: ConstPtr, sparts: ULong, rmsg: MutPtr, rbytes: ULong): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendvsncR(coid, siov.rawAddress.toString(), sparts.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()) as String).toLong()

public actual fun msgSendv(coid: CInt, siov: ConstPtr, sparts: ULong, riov: ConstPtr, rparts: ULong): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendv(coid, siov.rawAddress.toString(), sparts.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()) as String).toLong()

public actual fun msgSendvR(coid: CInt, siov: ConstPtr, sparts: ULong, riov: ConstPtr, rparts: ULong): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendvR(coid, siov.rawAddress.toString(), sparts.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()) as String).toLong()

public actual fun msgSendvnc(coid: CInt, siov: ConstPtr, sparts: ULong, riov: ConstPtr, rparts: ULong): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendvnc(coid, siov.rawAddress.toString(), sparts.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()) as String).toLong()

public actual fun msgSendvncR(coid: CInt, siov: ConstPtr, sparts: ULong, riov: ConstPtr, rparts: ULong): CLong =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendvncR(coid, siov.rawAddress.toString(), sparts.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()) as String).toLong()

public actual fun msgReceive(chid: CInt, msg: MutPtr, bytes: ULong, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReceive(chid, msg.rawAddress.toString(), bytes.toLong().toString(), info.rawAddress.toString()) as Int)

public actual fun msgReceiveR(chid: CInt, msg: MutPtr, bytes: ULong, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReceiveR(chid, msg.rawAddress.toString(), bytes.toLong().toString(), info.rawAddress.toString()) as Int)

public actual fun msgReceivev(chid: CInt, iov: ConstPtr, parts: ULong, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReceivev(chid, iov.rawAddress.toString(), parts.toLong().toString(), info.rawAddress.toString()) as Int)

public actual fun msgReceivevR(chid: CInt, iov: ConstPtr, parts: ULong, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReceivevR(chid, iov.rawAddress.toString(), parts.toLong().toString(), info.rawAddress.toString()) as Int)

public actual fun msgReceivePulse(chid: CInt, pulse: MutPtr, bytes: ULong, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReceivePulse(chid, pulse.rawAddress.toString(), bytes.toLong().toString(), info.rawAddress.toString()) as Int)

public actual fun msgReceivePulseR(chid: CInt, pulse: MutPtr, bytes: ULong, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReceivePulseR(chid, pulse.rawAddress.toString(), bytes.toLong().toString(), info.rawAddress.toString()) as Int)

public actual fun msgReceivePulsev(chid: CInt, iov: ConstPtr, parts: ULong, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReceivePulsev(chid, iov.rawAddress.toString(), parts.toLong().toString(), info.rawAddress.toString()) as Int)

public actual fun msgReceivePulsevR(chid: CInt, iov: ConstPtr, parts: ULong, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReceivePulsevR(chid, iov.rawAddress.toString(), parts.toLong().toString(), info.rawAddress.toString()) as Int)

public actual fun msgReply(rcvid: CInt, status: CLong, msg: ConstPtr, bytes: ULong): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReply(rcvid, status.toString(), msg.rawAddress.toString(), bytes.toLong().toString()) as Int)

public actual fun msgReplyR(rcvid: CInt, status: CLong, msg: ConstPtr, bytes: ULong): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReplyR(rcvid, status.toString(), msg.rawAddress.toString(), bytes.toLong().toString()) as Int)

public actual fun msgReplyv(rcvid: CInt, status: CLong, iov: ConstPtr, parts: ULong): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReplyv(rcvid, status.toString(), iov.rawAddress.toString(), parts.toLong().toString()) as Int)

public actual fun msgReplyvR(rcvid: CInt, status: CLong, iov: ConstPtr, parts: ULong): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReplyvR(rcvid, status.toString(), iov.rawAddress.toString(), parts.toLong().toString()) as Int)

public actual fun msgReadiov(rcvid: CInt, iov: ConstPtr, parts: ULong, offset: ULong, flags: CInt): Long =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReadiov(rcvid, iov.rawAddress.toString(), parts.toLong().toString(), offset.toLong().toString(), flags) as String).toLong()

public actual fun msgReadiovR(rcvid: CInt, iov: ConstPtr, parts: ULong, offset: ULong, flags: CInt): Long =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReadiovR(rcvid, iov.rawAddress.toString(), parts.toLong().toString(), offset.toLong().toString(), flags) as String).toLong()

public actual fun msgRead(rcvid: CInt, msg: MutPtr, bytes: ULong, offset: ULong): Long =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgRead(rcvid, msg.rawAddress.toString(), bytes.toLong().toString(), offset.toLong().toString()) as String).toLong()

public actual fun msgReadR(rcvid: CInt, msg: MutPtr, bytes: ULong, offset: ULong): Long =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReadR(rcvid, msg.rawAddress.toString(), bytes.toLong().toString(), offset.toLong().toString()) as String).toLong()

public actual fun msgReadv(rcvid: CInt, iov: ConstPtr, parts: ULong, offset: ULong): Long =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReadv(rcvid, iov.rawAddress.toString(), parts.toLong().toString(), offset.toLong().toString()) as String).toLong()

public actual fun msgReadvR(rcvid: CInt, iov: ConstPtr, parts: ULong, offset: ULong): Long =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReadvR(rcvid, iov.rawAddress.toString(), parts.toLong().toString(), offset.toLong().toString()) as String).toLong()

public actual fun msgWrite(rcvid: CInt, msg: ConstPtr, bytes: ULong, offset: ULong): Long =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgWrite(rcvid, msg.rawAddress.toString(), bytes.toLong().toString(), offset.toLong().toString()) as String).toLong()

public actual fun msgWriteR(rcvid: CInt, msg: ConstPtr, bytes: ULong, offset: ULong): Long =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgWriteR(rcvid, msg.rawAddress.toString(), bytes.toLong().toString(), offset.toLong().toString()) as String).toLong()

public actual fun msgWritev(rcvid: CInt, iov: ConstPtr, parts: ULong, offset: ULong): Long =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgWritev(rcvid, iov.rawAddress.toString(), parts.toLong().toString(), offset.toLong().toString()) as String).toLong()

public actual fun msgWritevR(rcvid: CInt, iov: ConstPtr, parts: ULong, offset: ULong): Long =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgWritevR(rcvid, iov.rawAddress.toString(), parts.toLong().toString(), offset.toLong().toString()) as String).toLong()

public actual fun msgSendPulse(coid: CInt, priority: CInt, code: CInt, value: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendPulse(coid, priority, code, value) as Int)

public actual fun msgSendPulseR(coid: CInt, priority: CInt, code: CInt, value: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendPulseR(coid, priority, code, value) as Int)

public actual fun msgSendPulsePtr(coid: CInt, priority: CInt, code: CInt, value: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendPulsePtr(coid, priority, code, value.rawAddress.toString()) as Int)

public actual fun msgSendPulsePtrR(coid: CInt, priority: CInt, code: CInt, value: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendPulsePtrR(coid, priority, code, value.rawAddress.toString()) as Int)

public actual fun msgDeliverEvent(rcvid: CInt, event: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgDeliverEvent(rcvid, event.rawAddress.toString()) as Int)

public actual fun msgDeliverEventR(rcvid: CInt, event: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgDeliverEventR(rcvid, event.rawAddress.toString()) as Int)

public actual fun msgVerifyEvent(rcvid: CInt, event: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgVerifyEvent(rcvid, event.rawAddress.toString()) as Int)

public actual fun msgVerifyEventR(rcvid: CInt, event: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgVerifyEventR(rcvid, event.rawAddress.toString()) as Int)

public actual fun msgRegisterEvent(event: MutPtr, coid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgRegisterEvent(event.rawAddress.toString(), coid) as Int)

public actual fun msgRegisterEventR(event: MutPtr, coid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgRegisterEventR(event.rawAddress.toString(), coid) as Int)

public actual fun msgUnregisterEvent(event: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgUnregisterEvent(event.rawAddress.toString()) as Int)

public actual fun msgUnregisterEventR(event: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgUnregisterEventR(event.rawAddress.toString()) as Int)

public actual fun msgInfo(rcvid: CInt, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgInfo(rcvid, info.rawAddress.toString()) as Int)

public actual fun msgInfoR(rcvid: CInt, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgInfoR(rcvid, info.rawAddress.toString()) as Int)

public actual fun msgKeyData(rcvid: CInt, oper: CInt, key: UInt, newkey: MutPtr, iov: ConstPtr, parts: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgKeyData(rcvid, oper, key.toInt(), newkey.rawAddress.toString(), iov.rawAddress.toString(), parts) as Int)

public actual fun msgKeyDataR(rcvid: CInt, oper: CInt, key: UInt, newkey: MutPtr, iov: ConstPtr, parts: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgKeyDataR(rcvid, oper, key.toInt(), newkey.rawAddress.toString(), iov.rawAddress.toString(), parts) as Int)

public actual fun msgError(rcvid: CInt, err: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgError(rcvid, err) as Int)

public actual fun msgErrorR(rcvid: CInt, err: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgErrorR(rcvid, err) as Int)

public actual fun msgCurrent(rcvid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgCurrent(rcvid) as Int)

public actual fun msgCurrentR(rcvid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgCurrentR(rcvid) as Int)

public actual fun msgSendAsyncGbl(coid: CInt, smsg: ConstPtr, sbytes: ULong, msgPrio: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendAsyncGbl(coid, smsg.rawAddress.toString(), sbytes.toLong().toString(), msgPrio.toInt()) as Int)

public actual fun msgSendAsync(coid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgSendAsync(coid) as Int)

public actual fun msgReceiveAsyncGbl(chid: CInt, rmsg: MutPtr, rbytes: ULong, info: MutPtr, coid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReceiveAsyncGbl(chid, rmsg.rawAddress.toString(), rbytes.toLong().toString(), info.rawAddress.toString(), coid) as Int)

public actual fun msgReceiveAsync(chid: CInt, iov: ConstPtr, parts: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgReceiveAsync(chid, iov.rawAddress.toString(), parts.toInt()) as Int)

public actual fun msgPause(rcvid: CInt, cookie: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgPause(rcvid, cookie.toInt()) as Int)

public actual fun msgPauseR(rcvid: CInt, cookie: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoMsgPauseR(rcvid, cookie.toInt()) as Int)

public actual fun signalKill(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalKill(nd.toInt(), pid, tid, signo, code, value) as Int)

public actual fun signalKillR(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalKillR(nd.toInt(), pid, tid, signo, code, value) as Int)

public actual fun signalKillSigval(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalKillSigval(nd.toInt(), pid, tid, signo, code, value.rawAddress.toString()) as Int)

public actual fun signalKillSigvalR(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalKillSigvalR(nd.toInt(), pid, tid, signo, code, value.rawAddress.toString()) as Int)

public actual fun signalReturn(info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalReturn(info.rawAddress.toString()) as Int)

public actual fun signalFault(sigcode: CUint, regs: MutPtr, refaddr: ULong): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalFault(sigcode.toInt(), regs.rawAddress.toString(), refaddr.toLong().toString()) as Int)

public actual fun signalAction(pid: PidT, sigstub: CFnPtr, signo: CInt, act: ConstPtr, oact: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalAction(pid, sigstub.rawAddress.toString(), signo, act.rawAddress.toString(), oact.rawAddress.toString()) as Int)

public actual fun signalActionR(pid: PidT, sigstub: CFnPtr, signo: CInt, act: ConstPtr, oact: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalActionR(pid, sigstub.rawAddress.toString(), signo, act.rawAddress.toString(), oact.rawAddress.toString()) as Int)

public actual fun signalProcmask(pid: PidT, tid: CInt, how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalProcmask(pid, tid, how, set.rawAddress.toString(), oldset.rawAddress.toString()) as Int)

public actual fun signalProcmaskR(pid: PidT, tid: CInt, how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalProcmaskR(pid, tid, how, set.rawAddress.toString(), oldset.rawAddress.toString()) as Int)

public actual fun signalSuspend(set: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalSuspend(set.rawAddress.toString()) as Int)

public actual fun signalSuspendR(set: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalSuspendR(set.rawAddress.toString()) as Int)

public actual fun signalWaitinfo(set: ConstPtr, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalWaitinfo(set.rawAddress.toString(), info.rawAddress.toString()) as Int)

public actual fun signalWaitinfoR(set: ConstPtr, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalWaitinfoR(set.rawAddress.toString(), info.rawAddress.toString()) as Int)

public actual fun signalWaitinfoMask(set: ConstPtr, info: MutPtr, mask: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalWaitinfoMask(set.rawAddress.toString(), info.rawAddress.toString(), mask.rawAddress.toString()) as Int)

public actual fun signalWaitinfoMaskR(set: ConstPtr, info: MutPtr, mask: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSignalWaitinfoMaskR(set.rawAddress.toString(), info.rawAddress.toString(), mask.rawAddress.toString()) as Int)

public actual fun threadCreate(pid: PidT, func: CFnPtr, arg: MutPtr, attr: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadCreate(pid, func.rawAddress.toString(), arg.rawAddress.toString(), attr.rawAddress.toString()) as Int)

public actual fun threadCreateR(pid: PidT, func: CFnPtr, arg: MutPtr, attr: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadCreateR(pid, func.rawAddress.toString(), arg.rawAddress.toString(), attr.rawAddress.toString()) as Int)

public actual fun threadDestroy(tid: CInt, priority: CInt, status: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadDestroy(tid, priority, status.rawAddress.toString()) as Int)

public actual fun threadDestroyR(tid: CInt, priority: CInt, status: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadDestroyR(tid, priority, status.rawAddress.toString()) as Int)

public actual fun threadDetach(tid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadDetach(tid) as Int)

public actual fun threadDetachR(tid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadDetachR(tid) as Int)

public actual fun threadJoin(tid: CInt, status: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadJoin(tid, status.rawAddress.toString()) as Int)

public actual fun threadJoinR(tid: CInt, status: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadJoinR(tid, status.rawAddress.toString()) as Int)

public actual fun threadCancel(tid: CInt, canstub: CFnPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadCancel(tid, canstub.rawAddress.toString()) as Int)

public actual fun threadCancelR(tid: CInt, canstub: CFnPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadCancelR(tid, canstub.rawAddress.toString()) as Int)

public actual fun threadCtl(cmd: CInt, data: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadCtl(cmd, data.rawAddress.toString()) as Int)

public actual fun threadCtlR(cmd: CInt, data: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadCtlR(cmd, data.rawAddress.toString()) as Int)

public actual fun threadCtlExt(pid: PidT, tid: CInt, cmd: CInt, data: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadCtlExt(pid, tid, cmd, data.rawAddress.toString()) as Int)

public actual fun threadCtlExtR(pid: PidT, tid: CInt, cmd: CInt, data: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoThreadCtlExtR(pid, tid, cmd, data.rawAddress.toString()) as Int)

public actual fun interruptHookTrace(handler: CFnPtr?, flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptHookTrace((handler?.rawAddress ?: 0L).toString(), flags.toInt()) as Int)

public actual fun interruptHookIdle(handler: CFnPtr?, flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptHookIdle((handler?.rawAddress ?: 0L).toString(), flags.toInt()) as Int)

public actual fun interruptHookIdle2(handler: CFnPtr?, flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptHookIdle2((handler?.rawAddress ?: 0L).toString(), flags.toInt()) as Int)

public actual fun interruptHookOverdriveEvent(event: ConstPtr, flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptHookOverdriveEvent(event.rawAddress.toString(), flags.toInt()) as Int)

public actual fun interruptAttachEvent(intr: CInt, event: ConstPtr, flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptAttachEvent(intr, event.rawAddress.toString(), flags.toInt()) as Int)

public actual fun interruptAttachEventR(intr: CInt, event: ConstPtr, flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptAttachEventR(intr, event.rawAddress.toString(), flags.toInt()) as Int)

public actual fun interruptAttach(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptAttach(intr, (handler?.rawAddress ?: 0L).toString(), area.rawAddress.toString(), size, flags.toInt()) as Int)

public actual fun interruptAttachR(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptAttachR(intr, (handler?.rawAddress ?: 0L).toString(), area.rawAddress.toString(), size, flags.toInt()) as Int)

public actual fun interruptAttachArray(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptAttachArray(intr, (handler?.rawAddress ?: 0L).toString(), area.rawAddress.toString(), size, flags.toInt()) as Int)

public actual fun interruptAttachArrayR(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptAttachArrayR(intr, (handler?.rawAddress ?: 0L).toString(), area.rawAddress.toString(), size, flags.toInt()) as Int)

public actual fun interruptDetach(id: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptDetach(id) as Int)

public actual fun interruptDetachR(id: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptDetachR(id) as Int)

public actual fun interruptWait(flags: CInt, timeout: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptWait(flags, timeout.rawAddress.toString()) as Int)

public actual fun interruptWaitR(flags: CInt, timeout: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptWaitR(flags, timeout.rawAddress.toString()) as Int)

public actual fun interruptCharacteristic(type: CInt, id: CInt, new: MutPtr, old: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptCharacteristic(type, id, new.rawAddress.toString(), old.rawAddress.toString()) as Int)

public actual fun interruptCharacteristicR(type: CInt, id: CInt, new: MutPtr, old: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptCharacteristicR(type, id, new.rawAddress.toString(), old.rawAddress.toString()) as Int)

public actual fun schedGet(pid: PidT, tid: CInt, param: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedGet(pid, tid, param.rawAddress.toString()) as Int)

public actual fun schedGetR(pid: PidT, tid: CInt, param: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedGetR(pid, tid, param.rawAddress.toString()) as Int)

public actual fun schedGetCpuNum(): CUint =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedGetCpuNum() as Int).toUInt()

public actual fun schedSet(pid: PidT, tid: CInt, algorithm: CInt, param: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedSet(pid, tid, algorithm, param.rawAddress.toString()) as Int)

public actual fun schedSetR(pid: PidT, tid: CInt, algorithm: CInt, param: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedSetR(pid, tid, algorithm, param.rawAddress.toString()) as Int)

public actual fun schedInfo(pid: PidT, algorithm: CInt, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedInfo(pid, algorithm, info.rawAddress.toString()) as Int)

public actual fun schedInfoR(pid: PidT, algorithm: CInt, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedInfoR(pid, algorithm, info.rawAddress.toString()) as Int)

public actual fun schedYield(): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedYield() as Int)

public actual fun schedYieldR(): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedYieldR() as Int)

public actual fun schedCtl(cmd: CInt, data: MutPtr, length: ULong): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedCtl(cmd, data.rawAddress.toString(), length.toLong().toString()) as Int)

public actual fun schedCtlR(cmd: CInt, data: MutPtr, length: ULong): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedCtlR(cmd, data.rawAddress.toString(), length.toLong().toString()) as Int)

public actual fun schedJobCreate(job: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedJobCreate(job.rawAddress.toString()) as Int)

public actual fun schedJobCreateR(job: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedJobCreateR(job.rawAddress.toString()) as Int)

public actual fun schedJobDestroy(job: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedJobDestroy(job.rawAddress.toString()) as Int)

public actual fun schedJobDestroyR(job: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedJobDestroyR(job.rawAddress.toString()) as Int)

public actual fun schedWaypoint(job: MutPtr, new: ConstPtr, max: ConstPtr, old: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedWaypoint(job.rawAddress.toString(), new.rawAddress.toString(), max.rawAddress.toString(), old.rawAddress.toString()) as Int)

public actual fun schedWaypointR(job: MutPtr, new: ConstPtr, max: ConstPtr, old: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSchedWaypointR(job.rawAddress.toString(), new.rawAddress.toString(), max.rawAddress.toString(), old.rawAddress.toString()) as Int)

public actual fun timerCreate(id: ClockidT, notify: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerCreate(id, notify.rawAddress.toString()) as Int)

public actual fun timerCreateR(id: ClockidT, notify: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerCreateR(id, notify.rawAddress.toString()) as Int)

public actual fun timerDestroy(id: TimerT): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerDestroy(id) as Int)

public actual fun timerDestroyR(id: TimerT): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerDestroyR(id) as Int)

public actual fun timerSettime(id: TimerT, flags: CInt, itime: ConstPtr, oitime: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerSettime(id, flags, itime.rawAddress.toString(), oitime.rawAddress.toString()) as Int)

public actual fun timerSettimeR(id: TimerT, flags: CInt, itime: ConstPtr, oitime: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerSettimeR(id, flags, itime.rawAddress.toString(), oitime.rawAddress.toString()) as Int)

public actual fun timerInfo(pid: PidT, id: TimerT, flags: CInt, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerInfo(pid, id, flags, info.rawAddress.toString()) as Int)

public actual fun timerInfoR(pid: PidT, id: TimerT, flags: CInt, info: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerInfoR(pid, id, flags, info.rawAddress.toString()) as Int)

public actual fun timerAlarm(id: ClockidT, itime: ConstPtr, otime: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerAlarm(id, itime.rawAddress.toString(), otime.rawAddress.toString()) as Int)

public actual fun timerAlarmR(id: ClockidT, itime: ConstPtr, otime: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerAlarmR(id, itime.rawAddress.toString(), otime.rawAddress.toString()) as Int)

public actual fun timerTimeout(id: ClockidT, flags: CInt, notify: ConstPtr, ntime: ConstPtr, otime: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerTimeout(id, flags, notify.rawAddress.toString(), ntime.rawAddress.toString(), otime.rawAddress.toString()) as Int)

public actual fun timerTimeoutR(id: ClockidT, flags: CInt, notify: ConstPtr, ntime: ConstPtr, otime: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoTimerTimeoutR(id, flags, notify.rawAddress.toString(), ntime.rawAddress.toString(), otime.rawAddress.toString()) as Int)

public actual fun syncTypeCreate(type: CUint, sync: MutPtr, attr: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncTypeCreate(type.toInt(), sync.rawAddress.toString(), attr.rawAddress.toString()) as Int)

public actual fun syncTypeCreateR(type: CUint, sync: MutPtr, attr: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncTypeCreateR(type.toInt(), sync.rawAddress.toString(), attr.rawAddress.toString()) as Int)

public actual fun syncDestroy(sync: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncDestroy(sync.rawAddress.toString()) as Int)

public actual fun syncDestroyR(sync: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncDestroyR(sync.rawAddress.toString()) as Int)

public actual fun syncCtl(cmd: CInt, sync: MutPtr, data: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncCtl(cmd, sync.rawAddress.toString(), data.rawAddress.toString()) as Int)

public actual fun syncCtlR(cmd: CInt, sync: MutPtr, data: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncCtlR(cmd, sync.rawAddress.toString(), data.rawAddress.toString()) as Int)

public actual fun syncMutexEvent(sync: MutPtr, event: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncMutexEvent(sync.rawAddress.toString(), event.rawAddress.toString()) as Int)

public actual fun syncMutexEventR(sync: MutPtr, event: ConstPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncMutexEventR(sync.rawAddress.toString(), event.rawAddress.toString()) as Int)

public actual fun syncMutexLock(sync: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncMutexLock(sync.rawAddress.toString()) as Int)

public actual fun syncMutexLockR(sync: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncMutexLockR(sync.rawAddress.toString()) as Int)

public actual fun syncMutexUnlock(sync: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncMutexUnlock(sync.rawAddress.toString()) as Int)

public actual fun syncMutexUnlockR(sync: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncMutexUnlockR(sync.rawAddress.toString()) as Int)

public actual fun syncMutexRevive(sync: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncMutexRevive(sync.rawAddress.toString()) as Int)

public actual fun syncMutexReviveR(sync: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncMutexReviveR(sync.rawAddress.toString()) as Int)

public actual fun syncCondvarWait(sync: MutPtr, mutex: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncCondvarWait(sync.rawAddress.toString(), mutex.rawAddress.toString()) as Int)

public actual fun syncCondvarWaitR(sync: MutPtr, mutex: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncCondvarWaitR(sync.rawAddress.toString(), mutex.rawAddress.toString()) as Int)

public actual fun syncCondvarSignal(sync: MutPtr, all: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncCondvarSignal(sync.rawAddress.toString(), all) as Int)

public actual fun syncCondvarSignalR(sync: MutPtr, all: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncCondvarSignalR(sync.rawAddress.toString(), all) as Int)

public actual fun syncSemPost(sync: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncSemPost(sync.rawAddress.toString()) as Int)

public actual fun syncSemPostR(sync: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncSemPostR(sync.rawAddress.toString()) as Int)

public actual fun syncSemWait(sync: MutPtr, tryto: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncSemWait(sync.rawAddress.toString(), tryto) as Int)

public actual fun syncSemWaitR(sync: MutPtr, tryto: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoSyncSemWaitR(sync.rawAddress.toString(), tryto) as Int)

public actual fun clockTime(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoClockTime(id, new.rawAddress.toString(), old.rawAddress.toString()) as Int)

public actual fun clockTimeR(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoClockTimeR(id, new.rawAddress.toString(), old.rawAddress.toString()) as Int)

public actual fun clockAdjust(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoClockAdjust(id, new.rawAddress.toString(), old.rawAddress.toString()) as Int)

public actual fun clockAdjustR(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoClockAdjustR(id, new.rawAddress.toString(), old.rawAddress.toString()) as Int)

public actual fun clockPeriod(id: ClockidT, new: ConstPtr, old: MutPtr, reserved: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoClockPeriod(id, new.rawAddress.toString(), old.rawAddress.toString(), reserved) as Int)

public actual fun clockPeriodR(id: ClockidT, new: ConstPtr, old: MutPtr, reserved: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoClockPeriodR(id, new.rawAddress.toString(), old.rawAddress.toString(), reserved) as Int)

public actual fun clockId(pid: PidT, tid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoClockId(pid, tid) as Int)

public actual fun clockIdR(pid: PidT, tid: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoClockIdR(pid, tid) as Int)

public actual fun interruptMask(intr: CInt, id: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptMask(intr, id) as Int)

public actual fun interruptUnmask(intr: CInt, id: CInt): CInt =
    (unixNtoNeutrinoNapiAddon.libcUnixNtoNeutrinoInterruptUnmask(intr, id) as Int)
